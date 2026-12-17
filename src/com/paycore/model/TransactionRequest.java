package com.paycore.model;

import com.paycore.enums.PaymentMode;

public class TransactionRequest {
    private final String txId,fromId,toId;
    private final long amount;
    private final int day;
    private final PaymentMode mode;
    public TransactionRequest(String txId,String fromId,String toId,long amount,int day,PaymentMode mode){
        this.txId=txId;
        this.fromId=fromId;
        this.toId=toId;
        this.amount=amount;
        this.day=day;
        this.mode =mode;
    }
    public String getTxId(){ return txId;}
    public String getFromId() { return fromId; }
    public String getToId() { return toId; }
    public long getAmount() { return amount; }
    public int getDay() { return day; }
    public PaymentMode getMode() { return mode; }
}
