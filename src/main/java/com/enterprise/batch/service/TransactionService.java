package com.enterprise.batch.service;

import com.enterprise.batch.dao.TransactionDao;
import com.enterprise.batch.dao.TransactionDaoImpl;
import com.enterprise.batch.exception.TransactionProcessingException;
import com.enterprise.batch.model.Transaction;
import com.enterprise.batch.util.DBConnectionUtil;

import java.sql.Connection;
public class TransactionService {
    
    private TransactionDao transactionDao = new TransactionDaoImpl();

    public void execute(Transaction txn) throws TransactionProcessingException {
        Connection conn = null;

        try {
            conn = DBConnectionUtil.getConnection();
            conn.setAutoCommit(false);

            transactionDao.processTransaction(conn, txn);

            conn.commit();

        } catch (Exception e) {
            try {
                if(conn != null) conn.rollback();
            } catch (Exception e1) {
                throw new TransactionProcessingException("Failed to process transaction", e1);
            }
        } finally {
            try {
                if(conn != null) {
                    conn.close();

                }
            } catch (Exception ignored) {}
        }
    }

    
}
