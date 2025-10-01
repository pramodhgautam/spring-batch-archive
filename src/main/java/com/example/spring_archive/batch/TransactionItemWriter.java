//package com.example.spring_archive.batch;
//
//import com.example.spring_archive.entity.Transaction;
//import org.springframework.batch.item.database.JdbcBatchItemWriter;
//import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
//import org.springframework.batch.item.database.BeanPropertyItemSqlParameterSourceProvider;
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import javax.sql.DataSource;
//
//@Configuration
//public class TransactionItemWriter {
//
//    @Bean
//    public JdbcBatchItemWriter<Transaction> writer(@Qualifier("archiveDataSource") DataSource archiveDataSource) {
//        return new JdbcBatchItemWriterBuilder<Transaction>()
//                .itemSqlParameterSourceProvider(new BeanPropertyItemSqlParameterSourceProvider<>())
//                .sql("INSERT INTO transactions (id, rec_date, amount, customer_id) " +
//                        "VALUES (:id, :recDate, :amount, :customerId)")
//                .dataSource(archiveDataSource)
//                .build();
//    }
//}
