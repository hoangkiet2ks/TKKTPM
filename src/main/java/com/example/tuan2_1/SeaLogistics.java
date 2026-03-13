package com.example.tuan2_1;

public class SeaLogistics extends Logistics {
    private static SeaLogistics instance;

    private SeaLogistics() {}

    public static SeaLogistics getInstance() {
        if (instance == null) {
            instance = new SeaLogistics();
        }
        return instance;
    }

    @Override
    public Transport createTransport() {
        return new Ship();
    }
}
