package com.example.tuan2_1;

public class Main {
    public static void main(String[] args) {
        Logistics roadLogistics = RoadLogistics.getInstance();
        roadLogistics.planDelivery();

        Logistics seaLogistics = SeaLogistics.getInstance();
        seaLogistics.planDelivery();
    }
}
