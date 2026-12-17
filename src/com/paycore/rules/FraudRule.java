package com.paycore.rules;

import com.paycore.model.TransactionRequest;

public interface FraudRule {
    boolean isSafe(TransactionRequest req, AccountView sender);
}
