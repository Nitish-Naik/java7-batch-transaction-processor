package com.enterprise.batch.util;

import com.enterprise.batch.model.Transaction;

import java.io.FileWriter;
import java.util.List;

public class ReportGenerator {

    public static void generate(List<Transaction> failed)
            throws Exception {

        FileWriter writer =
                new FileWriter("batch-summary-report.txt");

        writer.write("Batch Processing Summary\n");
        writer.write("========================\n");
        writer.write("Failed Transactions: " + failed.size() + "\n\n");

        for (Transaction txn : failed) {
            writer.write("Account: " + txn.getAccountNumber()
                    + " | Amount: " + txn.getAmount()
                    + " | Type: " + txn.getType() + "\n");
        }

        writer.close();
    }
}
