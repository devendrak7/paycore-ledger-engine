package com.paycore.rules;

import com.paycore.model.TransactionReceipt;

public interface TransactionLedger {
    boolean containsTxId(String txId);
    void record(TransactionReceipt receipt);
    TransactionReceipt[] snapshot();
}
