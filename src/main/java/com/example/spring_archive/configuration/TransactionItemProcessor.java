package com.example.spring_archive.configuration;

import com.example.spring_archive.entity.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class TransactionItemProcessor implements ItemProcessor<Transaction, Transaction> {

    private static final Logger logger = LoggerFactory.getLogger(TransactionItemProcessor.class);

    @Override
    public Transaction process(Transaction transaction) throws Exception {
        // You can add any processing logic here
        // For example: validation, transformation, etc.
        logger.debug("Processing transaction: {}", transaction.getId());
        return transaction;
    }
}