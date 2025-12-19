package com.enterprise.batch.dao;

import com.enterprise.batch.model.Transaction;
import org.apache.log4j.Logger;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TransactionDaoImpl implements TransactionDao {

    private static final Logger logger = Logger.getLogger(TransactionDaoImpl.class)
    public processTransaction(Connection conn, Transaction txn) throws Exception {
        // Check Account balance
        String balanceQuery = "select balance from accounts where account_number = ?";

        PreparedStatement balanceStmt = conn.prepareStatement(balanceQuery).setString(1, txn.getAccountNumber());

        ResultSet rs = balanceStmt.executeQuery();

        if(!rs.next()) {
            throw new Exception("Account not found");
        }

        double balance = rs.getDouble("balance")

        if("DEBIT".equals(txn.getType()) && balance < txn.getAmount().doubleValue()) {
            throw new Exception("Insufficient balance.")
        }

        // apply the transaction needs 
        double newBalance = "CREDIT".equals(txn.getType()) ? balance + txn.getAmount().doubleValue() : balance - txn.getAmount().doubleValue();

        String updateAccount = "UPDATE accounts SET balance = ? where account_number = ?";

        // update account balance

        PreparedStatement updateStmt = conn.prepareStatement(updateAccount);
        updateStmt.setDouble(1, newBalance);
        updateStmt.setString(2, txn.getAccountNumber());
        updateStmt.executeUpdate(); 

        // insert txn record

        String insertTxn = "INSERT INTO transactions(account_number, amount, type, status) " +
                "VALUES (?, ?, ?, ?)";

        PreparedStatement txnStmt = conn.prepareStatement(insertTxn);
        txnStmt.setString(1, txn.getAccountNumber());
        txnStmt.setString(2, txn.getAmount());
        txnStmt.setString(3, txn.getType());
        txnStmt.setString(4, "SUCCESS");

        txnStmt.executeUpdate();

        logger.info("Transaction processed for amount " + txn.getAccountNumber());



    }
}
