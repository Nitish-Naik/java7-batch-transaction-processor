package com.enterprise.batch.dao;

import com.enterprise.batch.model.Transaction;
import java.sql.Connection;


public class TransactionDao {
    void processTransaction(Connection conn, Transaction txn) throws Exception;
}   
