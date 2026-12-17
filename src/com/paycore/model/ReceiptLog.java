package com.paycore.model;
import com.paycore.rules.TransactionLedger;
import java.util.Arrays;
public class ReceiptLog implements TransactionLedger {
     private int size;
     private TransactionReceipt[] receipts;
     @Override
     public boolean containsTxId(String txId){
        if (txId == null) return false;
        for(int i =0;i<size;i++){
            if(txId.equals(receipts[i].getTxId())) return true;
        }
        return false;
    }
    @Override
    public void record(TransactionReceipt receipt){
        if(receipt==null) return;
        if(size==receipts.length){
            TransactionReceipt [] newReceipts = new TransactionReceipt[receipts.length*2];
            System.arraycopy(receipts, 0, newReceipts, 0, receipts.length);
            receipts = newReceipts;
        }
        receipts[size]=receipt;
        size++;
    }
    @Override
    public TransactionReceipt[] snapshot(){
        return Arrays.copyOf(receipts,size);
    }

    public  ReceiptLog(){
        this.receipts=new TransactionReceipt[4];
        this.size=0;
    }
}
