package com.example.tuan2_1;

abstract class Logistics {
    abstract Transport createTransport();

    public void planDelivery() {
        Transport t = createTransport();
        t.deliver();
    }

}