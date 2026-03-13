package com.example.tuan2_1;

public class RoadLogistics extends Logistics {
    private static RoadLogistics instance;

    private RoadLogistics() {}

    public static RoadLogistics getInstance() {
        if (instance == null) {
            instance = new RoadLogistics();
        }
        return instance;
    }

    @Override
    public Transport createTransport() {
        return new Truck();
    }
}
