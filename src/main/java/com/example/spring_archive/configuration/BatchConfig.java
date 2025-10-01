package com.example.spring_archive.configuration;

import com.example.spring_archive.entity.Transaction;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.database.JdbcCursorItemReader;
import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.batch.item.database.builder.JdbcCursorItemReaderBuilder;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
public class BatchConfig {

    // Reader - reads from main database
    @Bean
    public JdbcCursorItemReader<Transaction> transactionReader(DataSource dataSource) {
        return new JdbcCursorItemReaderBuilder<Transaction>()
                .name("transactionReader")
                .dataSource(dataSource)
                .sql("SELECT id, rec_date as recDate, amount, customer_id as customerId FROM dmbs_transaction_details_view")
                .rowMapper(new BeanPropertyRowMapper<>(Transaction.class))
                .build();
    }

    // Writer - writes to archive database
    @Bean
    public JdbcBatchItemWriter<Transaction> transactionWriter(@Qualifier("archiveDataSource") DataSource archiveDataSource) {
        return new JdbcBatchItemWriterBuilder<Transaction>()
                .dataSource(archiveDataSource)
                .sql("INSERT INTO transactions (id, rec_date, amount, customer_id) VALUES (?, ?, ?, ?)")
                .itemPreparedStatementSetter((transaction, ps) -> {
                    ps.setLong(1, transaction.getId());
                    ps.setDate(2, java.sql.Date.valueOf(transaction.getRecDate()));
                    ps.setDouble(3, transaction.getAmount());
                    ps.setLong(4, transaction.getCustomerId());
                })
                .build();
    }

    // Step 1: Archive transactions
    @Bean
    @Qualifier("archiveTransactionsStep") // Add qualifier
    public Step archiveTransactionsStep(JobRepository jobRepository,
                                        PlatformTransactionManager transactionManager,
                                        JdbcCursorItemReader<Transaction> transactionReader,
                                        JdbcBatchItemWriter<Transaction> transactionWriter) {
        return new StepBuilder("archiveTransactionsStep", jobRepository)
                .<Transaction, Transaction>chunk(10, transactionManager)
                .reader(transactionReader)
                .writer(transactionWriter)
                .build();
    }

    // Step 2: Cleanup main database
    @Bean
    @Qualifier("cleanupMainDatabaseStep") // Add qualifier
    public Step cleanupMainDatabaseStep(JobRepository jobRepository,
                                        PlatformTransactionManager transactionManager,
                                        @Qualifier("mainJdbcTemplate") org.springframework.jdbc.core.JdbcTemplate mainJdbcTemplate) {
        return new StepBuilder("cleanupMainDatabaseStep", jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    try {
                        // Check if there are records to clean up
                        String checkSql = "SELECT COUNT(*) FROM dmbs_transaction_details_view";
                        Long count = mainJdbcTemplate.queryForObject(checkSql, Long.class);

                        if (count != null && count > 0) {
                            String deleteSql = "DELETE FROM transactions WHERE id IN (SELECT id FROM dmbs_transaction_details_view)";
                            int deletedCount = mainJdbcTemplate.update(deleteSql);
                            System.out.println("✓ Cleaned up " + deletedCount + " records from main database");
                        } else {
                            System.out.println("ℹ️ No records to clean up from main database");
                        }
                    } catch (Exception e) {
                        System.err.println("❌ Error during cleanup: " + e.getMessage());
                        throw e;
                    }
                    return null;
                }, transactionManager)
                .build();
    }

    // Job definition - FIXED: Added @Qualifier annotations
    @Bean
    public Job archiveJob(JobRepository jobRepository,
                          @Qualifier("archiveTransactionsStep") Step archiveStep, // Add qualifier
                          @Qualifier("cleanupMainDatabaseStep") Step cleanupStep) { // Add qualifier
        return new JobBuilder("archiveJob", jobRepository)
                .start(archiveStep)
                .next(cleanupStep)
                .build();
    }
}