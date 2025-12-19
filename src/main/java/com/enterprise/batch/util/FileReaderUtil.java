package com.enterprise.batch.util;

import com.enterprise.batch.model.Transaction;

import java.io.BufferedReader;
import java.io.FileReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


public class FileReaderUtil {
    
    public static List<Transaction> readTransactions(String filepath) throws Exception {
        List<Transaction> transactions = new ArrayList<Transaction>();
        BufferedReader reader = new BufferedReader(new FileReader(filepath));

        String line;
        boolean header = true;

        while( (line = reader.readLine()) != null) {
            if(header) {
                header=false;
                continue;
            }

            String[] parts = line.split(",");

            if(parts.length != 3) continue;

            Transaction txn = new Transaction(
                parts[0], 
                new BigDecimal(parts[1]), 
                parts[2]
            );

            transactions.add(txn);
        }
        reader.close();
    
        return transactions;
    }
}
