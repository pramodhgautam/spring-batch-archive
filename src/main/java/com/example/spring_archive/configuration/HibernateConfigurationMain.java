//package com.example.spring_archive.configuration;
//
//import org.hibernate.SessionFactory;
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Primary;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.jdbc.datasource.DriverManagerDataSource;
//import org.springframework.orm.hibernate5.HibernateTransactionManager;
//import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
//import org.springframework.transaction.annotation.EnableTransactionManagement;
//
//import javax.sql.DataSource;
//import java.util.Properties;
//
//@Configuration
//@EnableTransactionManagement
//public class HibernateConfigurationMain {
//
//    @Value("${spring.datasource.main.driver-class-name}")
//    private String jdbcDriverClassName;
//
//    @Value("${spring.datasource.main.url}")
//    private String jdbcUrl;
//
//    @Value("${spring.datasource.main.username}")
//    private String jdbcUsername;
//
//    @Value("${spring.datasource.main.password}")
//    private String jdbcPassword;
//
//    @Value("${hibernate.dialect}")
//    private String hibernateDialect;
//
//    @Value("${hibernate.show_sql}")
//    private String hibernateShowSql;
//
//    @Value("${hibernate.format_sql}")
//    private String hibernateFormatSql;
//
//    @Value("${hibernate.jdbc.batch_size}")
//    private String hibernateJdbcBatchSize;
//
//    // ------------------------- Main DataSource -------------------------
//    @Bean(name = "mainDataSource")
//    @Primary
//    public DataSource mainDataSource() {
//        DriverManagerDataSource ds = new DriverManagerDataSource();
//        ds.setDriverClassName(jdbcDriverClassName);
//        ds.setUrl(jdbcUrl);
//        ds.setUsername(jdbcUsername);
//        ds.setPassword(jdbcPassword);
//        return ds;
//    }
//
//    // ------------------------- Main SessionFactory -------------------------
//    @Bean(name = "mainSessionFactory")
//    @Primary
//    public LocalSessionFactoryBean mainSessionFactory() {
//        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
//        sessionFactory.setDataSource(mainDataSource());
//        sessionFactory.setPackagesToScan("com.example.spring_archive.entity");
//        sessionFactory.setHibernateProperties(hibernateProperties());
//        return sessionFactory;
//    }
//
//    // ------------------------- Main TransactionManager -------------------------
//    @Bean(name = "mainTransactionManager")
//    @Primary
//    public HibernateTransactionManager mainTransactionManager() {
//        HibernateTransactionManager txManager = new HibernateTransactionManager();
//        txManager.setSessionFactory(mainSessionFactory().getObject());
//        return txManager;
//    }
//
//    // ------------------------- Default TransactionManager for Spring Batch -------------------------
//    @Bean(name = "transactionManager")
//    public HibernateTransactionManager batchTransactionManager() {
//        return mainTransactionManager(); // Spring Batch will use this
//    }
//
//    // --------- JdbcTemplate ---------
//    @Bean(name = "mainJdbcTemplate")
//    public JdbcTemplate mainJdbcTemplate(@Qualifier("mainDataSource") DataSource ds) {
//        return new JdbcTemplate(ds);
//    }
//
//    private Properties hibernateProperties() {
//        Properties props = new Properties();
//        props.put("hibernate.dialect", hibernateDialect);
//        props.put("hibernate.show_sql", hibernateShowSql);
////        props.put("hibernate.format_sql", hibernateFormatSql);
////        props.put("hibernate.jdbc.batch_size", hibernateJdbcBatchSize);
////        props.put("hibernate.temp.use_jdbc_metadata_defaults", false);
////        props.put("hibernate.jdbc.lob.non_contextual_creation", true);
////        props.put("hibernate.jdbc.use_streams_for_binary", true);
////        props.put("hibernate.cache.use_second_level_cache", true);
////        props.put("hibernate.cache.use_query_cache", true);
////        props.put("hibernate.cache.region.factory_class", "org.hibernate.cache.ehcache.EhCacheRegionFactory");
//        return props;
//    }
//}
