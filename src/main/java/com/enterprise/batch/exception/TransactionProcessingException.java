package com.enterprise.batch.exception;

public class TransactionProcessingException extends Exception {
    public TransactionProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}
