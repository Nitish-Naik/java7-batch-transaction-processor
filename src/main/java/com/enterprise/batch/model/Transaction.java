package com.enterprise.batch.model;
import java.math.BigDecimal;
public class Transaction {
    private static String accountNumber;
    private static BigDecimal amount;
    private static String type;
    private static String status;

    public Transaction(String accountNumber, BigDecimal amount, String type
    ) {
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.type = type;
    }


    public String getAccountNumber() {
        return accountNumber;
    }

    public String getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public String setStatus(String status) {
        this.status = status;
    }
}
