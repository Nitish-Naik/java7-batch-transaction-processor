package com.enterprise.batch.controller;

import com.enterprise.batch.model.Transaction;
import com.enterprise.batch.processor.TransactionProcessor;
import com.enterprise.batch.service.TransactionService;
import com.enterprise.batch.util.FileReaderUtil;
import org.apache.log4j.Logger;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.enterprise.batch.util.FailureTracker;
import com.enterprise.batch.util.ReportGenerator;

public class BatchJobController {

    private static final Logger logger = Logger.getLogger(BatchJobController.class);

    private static final int THREAD_POOL_SIZE = 5;

    public static void main(String[] args) {
        Runtime.getRuntime().addShutdownHook(new Thread() {
            public void run() {
                try {
                    ReportGenerator.generate(
                            FailureTracker.getFailedTransactions());
                } catch (Exception ignored) {
                }
            }
        });

        if (args.length == 0) {
            logger.error("CSV file path not provided");
            return;
        }

        try {
            List<Transaction> transactions = FileReaderUtil.readTransactions(args[0]);

            ExecutorService executor = Executors.newFixedThreadPool(THREAD_POOL_SIZE);

            TransactionService service = new TransactionService();

            for (Transaction txn : transactions) {
                executor.submit(
                        new TransactionProcessor(txn, service));
            }

            executor.shutdown();

            while (!executor.isTerminated()) {
                Thread.sleep(500);
            }

            logger.info("Batch job completed");

        } catch (Exception e) {
            logger.error("Batch job failed", e);
        }

        ReportGenerator.generate(
                FailureTracker.getFailedTransactions());

    }

}
