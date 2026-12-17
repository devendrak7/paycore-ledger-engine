package com.paycore.model;
import com.paycore.enums.TransactionStatus;

import com.paycore.enums.PaymentMode;

public final class TransactionReceipt {
    private final String txId,fromId, toId;
    private final long amount,fee,timestamp;
    private final PaymentMode mode;
    private final TransactionStatus status;
    private final int day;

    public String getTxId() { return txId;}
    public String getFromId() { return fromId;}
    public String getToId() { return toId;}
    public long getAmount() { return amount;}
    public long getFee() { return fee;}
    public long getTimestamp() { return timestamp;}
    public PaymentMode getMode() { return mode;}
    public TransactionStatus getStatus() { return status;}
    public int getDay() { return day;}

    private TransactionReceipt(Builder builder){
        this.txId=builder.txId;
        this.fromId = builder.fromId;
        this.toId = builder.toId;
        this.amount = builder.amount;
        this.fee = builder.fee;
        this.timestamp = builder.timestamp;
        this.mode = builder.mode;
        this.status = builder.status;
        this.day = builder.day;
    }

    public static class Builder{
        private  String txId,fromId, toId;
        private  long amount,fee,timestamp;
        private  PaymentMode mode;
        private  TransactionStatus status;
        private  int day;

        public Builder txId(String txId){
            this.txId=txId; return this; }
        public Builder fromId(String fromId) { this.fromId = fromId; return this; }
        public Builder toId(String toId) { this.toId = toId; return this; }
        public Builder amount(long amount) { this.amount = amount; return this; }
        public Builder fee(long fee) { this.fee = fee; return this; }
        public Builder timestamp(long timestamp) { this.timestamp = timestamp; return this; }
        public Builder mode(PaymentMode mode) { this.mode = mode; return this; }
        public Builder status(TransactionStatus status) { this.status = status; return this; }
        public Builder day(int day) { this.day = day; return this; }

        public TransactionReceipt build() {
            if (this.timestamp == 0L) {
                this.timestamp = System.currentTimeMillis();
            }
            return new TransactionReceipt(this);
        }
    }

    @Override
    public String toString() {
        return "TransactionReceipt{txId='"+txId+"',fromId='"+fromId+"',toId='"+toId
                +"',amount="+amount+",fee=" +fee + ", mode=" + mode
                + ", status=" + status + ",day=" +day + ",timestamp=" +timestamp + "}";
    }

    @Override
    public int hashCode() {
        return (txId == null) ? 0 : txId.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TransactionReceipt other = (TransactionReceipt) o;
        return this.txId != null && this.txId.equals(other.txId);
    }
}


