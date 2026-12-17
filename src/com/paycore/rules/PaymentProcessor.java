package com.paycore.rules;

import com.paycore.model.TransactionRequest;
import com.paycore.service.TransactionResult;

public interface PaymentProcessor {
    TransactionResult processPayment(TransactionRequest req);
    default void logAudit(String msg){
        System.out.println("[AUDIT] " + msg);
    }
}
