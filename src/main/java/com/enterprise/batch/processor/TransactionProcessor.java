package com.enterprise.batch.processor;

import com.enterprise.batch.model.Transaction;
import com.enterprise.batch.service.TransactionService;
import org.apache.log4j.Logger;
import com.enterprise.batch.util.FailureTracker;


public class TransactionProcessor implements Runnable {

    private static final Logger logger =
            Logger.getLogger(TransactionProcessor.class);

    private static final int MAX_RETRIES = 3;

    private Transaction transaction;
    private TransactionService service;

    public TransactionProcessor(Transaction transaction,
                                TransactionService service) {
        this.transaction = transaction;
        this.service = service;
    }

    public void run() {
        int attempt = 0;
        boolean success = false;

        while (attempt < MAX_RETRIES && !success) {
            try {
                attempt++;
                service.execute(transaction);
                success = true;
                transaction.setStatus("SUCCESS");
                logger.info("SUCCESS after " + attempt +
                        " attempt(s): " + transaction.getAccountNumber());
            } catch (Exception e) {
                logger.warn("Retry " + attempt +
                        " failed for account " +
                        transaction.getAccountNumber(), e);
            }
        }

        if (!success) {
            transaction.setStatus("FAILED");
            FailureTracker.add(transaction);
            // logger.error("Transaction permanently failed: "
            //         + transaction.getAccountNumber());
        }
    }
}
