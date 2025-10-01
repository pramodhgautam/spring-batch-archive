//package com.example.spring_archive.configuration;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.io.ClassPathResource;
//import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
//import org.springframework.jdbc.datasource.init.DatabasePopulator;
//
//import javax.sql.DataSource;
//import java.sql.Connection;
//
//@Configuration
//public class BatchTableInitializer {
//
//    private static final Logger logger = LoggerFactory.getLogger(BatchTableInitializer.class);
//
//    @Autowired
//    private DataSource dataSource;
//
//    @Bean
//    public CommandLineRunner initializeBatchTables() {
//        return args -> {
//            try (Connection connection = dataSource.getConnection()) {
//                // Check if batch tables already exist
//                boolean tablesExist = checkIfBatchTablesExist(connection);
//
//                if (!tablesExist) {
//                    logger.info("Spring Batch tables not found. Creating them...");
//                    createBatchTables(connection);
//                    logger.info("Spring Batch tables created successfully!");
//                } else {
//                    logger.info("Spring Batch tables already exist.");
//                }
//            } catch (Exception e) {
//                logger.error("Failed to initialize Spring Batch tables", e);
//            }
//        };
//    }
//
//    private boolean checkIfBatchTablesExist(Connection connection) {
//        try {
//            // Try to query one of the batch tables
//            connection.prepareStatement("SELECT 1 FROM BATCH_JOB_INSTANCE LIMIT 1").executeQuery();
//            return true;
//        } catch (Exception e) {
//            return false;
//        }
//    }
//
//    private void createBatchTables(Connection connection) {
//        try {
//            // Execute the correct Spring Batch schema
//            String[] sqlStatements = {
//                // Drop tables if they exist
//                "DROP TABLE IF EXISTS BATCH_STEP_EXECUTION_CONTEXT CASCADE",
//                "DROP TABLE IF EXISTS BATCH_JOB_EXECUTION_CONTEXT CASCADE",
//                "DROP TABLE IF EXISTS BATCH_STEP_EXECUTION CASCADE",
//                "DROP TABLE IF EXISTS BATCH_JOB_EXECUTION_PARAMS CASCADE",
//                "DROP TABLE IF EXISTS BATCH_JOB_EXECUTION CASCADE",
//                "DROP TABLE IF EXISTS BATCH_JOB_INSTANCE CASCADE",
//
//                // Create tables
//                "CREATE TABLE BATCH_JOB_INSTANCE (JOB_INSTANCE_ID BIGINT NOT NULL PRIMARY KEY, VERSION BIGINT, JOB_NAME VARCHAR(100) NOT NULL, JOB_KEY VARCHAR(32) NOT NULL, constraint JOB_INST_UN unique (JOB_NAME, JOB_KEY))",
//                "CREATE TABLE BATCH_JOB_EXECUTION (JOB_EXECUTION_ID BIGINT NOT NULL PRIMARY KEY, VERSION BIGINT, JOB_INSTANCE_ID BIGINT NOT NULL, CREATE_TIME TIMESTAMP NOT NULL, START_TIME TIMESTAMP DEFAULT NULL, END_TIME TIMESTAMP DEFAULT NULL, STATUS VARCHAR(10), EXIT_CODE VARCHAR(2500), EXIT_MESSAGE VARCHAR(2500), LAST_UPDATED TIMESTAMP, constraint JOB_INST_EXEC_FK foreign key (JOB_INSTANCE_ID) references BATCH_JOB_INSTANCE(JOB_INSTANCE_ID))",
//                "CREATE TABLE BATCH_JOB_EXECUTION_PARAMS (JOB_EXECUTION_ID BIGINT NOT NULL, TYPE_CD VARCHAR(6) NOT NULL, KEY_NAME VARCHAR(100) NOT NULL, STRING_VAL VARCHAR(250), DATE_VAL TIMESTAMP DEFAULT NULL, LONG_VAL BIGINT, DOUBLE_VAL DOUBLE PRECISION, IDENTIFYING CHAR(1) NOT NULL, constraint JOB_EXEC_PARAMS_FK foreign key (JOB_EXECUTION_ID) references BATCH_JOB_EXECUTION(JOB_EXECUTION_ID))",
//                "CREATE TABLE BATCH_STEP_EXECUTION (STEP_EXECUTION_ID BIGINT NOT NULL PRIMARY KEY, VERSION BIGINT NOT NULL, STEP_NAME VARCHAR(100) NOT NULL, JOB_EXECUTION_ID BIGINT NOT NULL, START_TIME TIMESTAMP NOT NULL, END_TIME TIMESTAMP DEFAULT NULL, STATUS VARCHAR(10), COMMIT_COUNT BIGINT, READ_COUNT BIGINT, FILTER_COUNT BIGINT, WRITE_COUNT BIGINT, READ_SKIP_COUNT BIGINT, WRITE_SKIP_COUNT BIGINT, PROCESS_SKIP_COUNT BIGINT, ROLLBACK_COUNT BIGINT, EXIT_CODE VARCHAR(2500), EXIT_MESSAGE VARCHAR(2500), LAST_UPDATED TIMESTAMP, constraint JOB_EXEC_STEP_FK foreign key (JOB_EXECUTION_ID) references BATCH_JOB_EXECUTION(JOB_EXECUTION_ID))",
//                "CREATE TABLE BATCH_STEP_EXECUTION_CONTEXT (STEP_EXECUTION_ID BIGINT NOT NULL PRIMARY KEY, SHORT_CONTEXT VARCHAR(2500) NOT NULL, SERIALIZED_CONTEXT TEXT, constraint STEP_EXEC_CTX_FK foreign key (STEP_EXECUTION_ID) references BATCH_STEP_EXECUTION(STEP_EXECUTION_ID))",
//                "CREATE TABLE BATCH_JOB_EXECUTION_CONTEXT (JOB_EXECUTION_ID BIGINT NOT NULL PRIMARY KEY, SHORT_CONTEXT VARCHAR(2500) NOT NULL, SERIALIZED_CONTEXT TEXT, constraint JOB_EXEC_CTX_FK foreign key (JOB_EXECUTION_ID) references BATCH_JOB_EXECUTION(JOB_EXECUTION_ID))",
//
//                // Create sequences
//                "CREATE SEQUENCE BATCH_JOB_SEQ",
//                "CREATE SEQUENCE BATCH_JOB_EXECUTION_SEQ",
//                "CREATE SEQUENCE BATCH_STEP_EXECUTION_SEQ"
//            };
//
//            for (String sql : sqlStatements) {
//                try {
//                    connection.prepareStatement(sql).execute();
//                } catch (Exception e) {
//                    logger.warn("Failed to execute SQL: {}", sql, e);
//                }
//            }
//        } catch (Exception e) {
//            throw new RuntimeException("Failed to create Spring Batch tables", e);
//        }
//    }
//}