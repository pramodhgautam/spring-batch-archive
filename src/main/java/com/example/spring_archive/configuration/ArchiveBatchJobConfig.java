//package com.example.spring_archive.configuration;
//
//import com.example.spring_archive.entity.Transaction;
//import org.springframework.batch.core.Job;
//import org.springframework.batch.core.Step;
//import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
//import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
//import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
//import org.springframework.batch.item.database.BeanPropertyItemSqlParameterSourceProvider;
//import org.springframework.batch.item.database.JdbcBatchItemWriter;
//import org.springframework.batch.item.database.JdbcPagingItemReader;
//import org.springframework.batch.item.database.Order;
//import org.springframework.batch.item.database.support.PostgresPagingQueryProvider;
//import org.springframework.batch.repeat.RepeatStatus;
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.jdbc.core.BeanPropertyRowMapper;
//import org.springframework.jdbc.core.JdbcTemplate;
//
//import javax.sql.DataSource;
//import java.util.Map;
//
//@Configuration
//@EnableBatchProcessing
//public class ArchiveBatchJobConfig {
//
//    private final DataSource mainDataSource;
//    private final DataSource archiveDataSource;
//
//    public ArchiveBatchJobConfig(@Qualifier("mainDataSource") DataSource mainDataSource,
//                                 @Qualifier("archiveDataSource") DataSource archiveDataSource) {
//        this.mainDataSource = mainDataSource;
//        this.archiveDataSource = archiveDataSource;
//    }
//
//    @Bean
//    public JdbcPagingItemReader<Transaction> reader() {
//        JdbcPagingItemReader<Transaction> reader = new JdbcPagingItemReader<>();
//        reader.setDataSource(mainDataSource);
//        reader.setPageSize(100);
//        reader.setRowMapper(new BeanPropertyRowMapper<>(Transaction.class));
//
//        // Paging query provider
//        PostgresPagingQueryProvider queryProvider = new PostgresPagingQueryProvider();
//        queryProvider.setSelectClause("id, rec_date, amount, customer_id");
//        queryProvider.setFromClause("from transactions");
//        queryProvider.setWhereClause("rec_date < CURRENT_DATE - INTERVAL '90 days'");
//        queryProvider.setSortKeys(Map.of("id", Order.ASCENDING));
//
//        reader.setQueryProvider(queryProvider);
//        return reader;
//    }
//
//    @Bean
//    public JdbcBatchItemWriter<Transaction> writer() {
//        JdbcBatchItemWriter<Transaction> writer = new JdbcBatchItemWriter<>();
//        writer.setDataSource(archiveDataSource);
//        writer.setSql("INSERT INTO transactions (id, rec_date, amount, customer_id) VALUES (:id, :recDate, :amount, :customerId)");
//        writer.setItemSqlParameterSourceProvider(new BeanPropertyItemSqlParameterSourceProvider<>());
//        return writer;
//    }
//
//    @Bean
//    public Step migrateStep(StepBuilderFactory stepBuilderFactory) {
//        return stepBuilderFactory.get("migrateStep")
//                .<Transaction, Transaction>chunk(100)
//                .reader(reader())
//                .writer(writer())
//                .build();
//    }
//
//    @Bean
//    public Step cleanupStep(StepBuilderFactory stepBuilderFactory, JdbcTemplate mainJdbcTemplate) {
//        return stepBuilderFactory.get("cleanupStep")
//                .tasklet((contribution, chunkContext) -> {
//                    mainJdbcTemplate.update("DELETE FROM transactions WHERE rec_date < CURRENT_DATE - INTERVAL '90 days'");
//                    return RepeatStatus.FINISHED;
//                })
//                .build();
//    }
//
//    @Bean
//    public Job archiveJob(JobBuilderFactory jobBuilderFactory, Step migrateStep, Step cleanupStep) {
//        return jobBuilderFactory.get("archiveJob")
//                .start(migrateStep)
//                .next(cleanupStep)
//                .build();
//    }
//}
