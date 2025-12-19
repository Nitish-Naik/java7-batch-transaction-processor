package com.enterprise.batch.util;

import com.enterprise.batch.model.Transaction;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class FailureTracker {

    private static List<Transaction> failedTransactions =
            Collections.synchronizedList(
                    new ArrayList<Transaction>());

    public static void add(Transaction txn) {
        failedTransactions.add(txn);
    }

    public static List<Transaction> getFailedTransactions() {
        return failedTransactions;
    }
}
