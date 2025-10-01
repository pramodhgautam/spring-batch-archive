//package com.example.spring_archive.batch;
//
//import com.example.spring_archive.entity.Transaction;
//import org.springframework.batch.core.Job;
//import org.springframework.batch.core.Step;
//import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
//import org.springframework.batch.core.explore.JobExplorer;
//import org.springframework.batch.core.explore.support.JobExplorerFactoryBean;
//import org.springframework.batch.core.job.builder.JobBuilder;
//import org.springframework.batch.core.launch.JobLauncher;
//import org.springframework.batch.core.launch.support.SimpleJobLauncher;
//import org.springframework.batch.core.repository.JobRepository;
//import org.springframework.batch.core.repository.support.JobRepositoryFactoryBean;
//import org.springframework.batch.core.step.builder.StepBuilder;
//import org.springframework.batch.item.database.JdbcBatchItemWriter;
//import org.springframework.batch.item.database.JdbcCursorItemReader;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Primary;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.transaction.PlatformTransactionManager;
//import org.springframework.batch.repeat.RepeatStatus;
//import org.springframework.beans.factory.annotation.Qualifier;
//
//import javax.sql.DataSource;
//
//@Configuration
//@EnableBatchProcessing
//public class BatchConfig {
//
//    private final DataSource mainDataSource;
//    private final PlatformTransactionManager mainTransactionManager;
//
//    public BatchConfig(@Qualifier("mainDataSource") DataSource mainDataSource,
//                       @Qualifier("mainTransactionManager") PlatformTransactionManager mainTransactionManager) {
//        this.mainDataSource = mainDataSource;
//        this.mainTransactionManager = mainTransactionManager;
//    }
//
//    // Configure Spring Batch to use mainDataSource
//    @Bean
//    @Primary
//    public JobRepository jobRepository() throws Exception {
//        JobRepositoryFactoryBean factory = new JobRepositoryFactoryBean();
//        factory.setDataSource(mainDataSource);
//        factory.setTransactionManager(mainTransactionManager);
//        factory.setIsolationLevelForCreate("ISOLATION_READ_COMMITTED");
//        factory.setTablePrefix("BATCH_");
//        factory.setMaxVarCharLength(1000);
//        return factory.getObject();
//    }
//
//    @Bean
//    @Primary
//    public JobLauncher jobLauncher(JobRepository jobRepository) {
//        SimpleJobLauncher jobLauncher = new SimpleJobLauncher();
//        jobLauncher.setJobRepository(jobRepository);
//        return jobLauncher;
//    }
//
//    @Bean
//    public JobExplorer jobExplorer() throws Exception {
//        JobExplorerFactoryBean factory = new JobExplorerFactoryBean();
//        factory.setDataSource(mainDataSource);
//        factory.setTablePrefix("BATCH_");
//        return factory.getObject();
//    }
//
//    // -------------------------
//    // Step 1: Migrate Step
//    // -------------------------
//    @Bean
//    public Step migrateStep(JobRepository jobRepository,
//                            JdbcCursorItemReader<Transaction> reader,
//                            JdbcBatchItemWriter<Transaction> writer) {
//
//        return new StepBuilder("migrateStep", jobRepository)
//                .<Transaction, Transaction>chunk(100, mainTransactionManager)
//                .reader(reader)
//                .writer(writer)
//                .build();
//    }
//
//    // -------------------------
//    // Step 2: Cleanup Step
//    // -------------------------
//    @Bean
//    public Step cleanupStep(JobRepository jobRepository,
//                            @Qualifier("mainJdbcTemplate") JdbcTemplate mainJdbcTemplate) {
//
//        return new StepBuilder("cleanupStep", jobRepository)
//                .tasklet((contribution, chunkContext) -> {
//                    mainJdbcTemplate.update(
//                            "DELETE FROM transactions WHERE rec_date < CURRENT_DATE - INTERVAL '90 days'"
//                    );
//                    return RepeatStatus.FINISHED;
//                }, mainTransactionManager)
//                .build();
//    }
//
//    // -------------------------
//    // Job Definition
//    // -------------------------
//    @Bean
//    public Job archiveJob(JobRepository jobRepository,
//                          @Qualifier("migrateStep") Step migrateStep,
//                          @Qualifier("cleanupStep") Step cleanupStep) {
//
//        return new JobBuilder("archiveJob", jobRepository)
//                .start(migrateStep)
//                .next(cleanupStep)
//                .build();
//    }
//}