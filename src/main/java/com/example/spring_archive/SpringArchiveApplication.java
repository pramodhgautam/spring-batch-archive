package com.example.spring_archive;

import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication(exclude = {
        HibernateJpaAutoConfiguration.class
})
@EnableBatchProcessing
@EnableScheduling
public class SpringArchiveApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringArchiveApplication.class, args);
        System.out.println("=========================================");
        System.out.println("🚀 Spring Batch Archive Application Started");
        System.out.println("✅ Scheduler will run every 2 minutes");
        System.out.println("✅ Application will keep running");
        System.out.println("=========================================");
    }
}