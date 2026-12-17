package com.paycore.enums;

public enum PaymentMode {
        UPI{
            @Override
            public long calculateFee(long amount){
                return 0L;
            }
        },
        CARD {
            @Override
            public long calculateFee(long amount) {
                if (amount<=0) {
                    return 0L;
                }
                return(amount*200)/10000;
            }
        },
        NET_BANKING {
            @Override
            public long calculateFee(long amount) {
                if (amount<=0) {
                    return 0L;
                }
                return 1000L;
            }
        };
        public abstract long calculateFee(long amount);
}

