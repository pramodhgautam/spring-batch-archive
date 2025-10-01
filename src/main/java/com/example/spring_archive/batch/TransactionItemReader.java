//package com.example.spring_archive.batch;
//
//import com.example.spring_archive.entity.Transaction;
//import org.springframework.batch.item.database.JdbcCursorItemReader;
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import javax.sql.DataSource;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//
//import org.springframework.jdbc.core.BeanPropertyRowMapper;
//import org.springframework.jdbc.core.RowMapper;
//
//@Configuration
//public class TransactionItemReader {
//
//    @Bean
//    public JdbcCursorItemReader<Transaction> reader(@Qualifier("mainDataSource") DataSource mainDataSource) {
//        JdbcCursorItemReader<Transaction> reader = new JdbcCursorItemReader<>();
//        reader.setDataSource(mainDataSource);
//        reader.setSql("SELECT id, rec_date AS recDate, amount, customer_id AS customerId FROM dmbs_transaction_details_view");
//        reader.setRowMapper(new BeanPropertyRowMapper<>(Transaction.class));
//        return reader;
//    }
//}