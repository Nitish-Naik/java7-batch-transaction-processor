package com.enterprise.batch;

import com.enterprise.batch.model.Transaction;
import com.enterprise.batch.service.TransactionService;
import org.junit.Test;

import java.math.BigDecimal;

public class TransactionServiceTest {

    @Test
    public void testCreditTransaction() throws Exception {
        TransactionService service = new TransactionService();

        Transaction txn = new Transaction(
                "ACC1001",
                new BigDecimal("100"),
                "CREDIT"
        );

        service.execute(txn);
    }
}
