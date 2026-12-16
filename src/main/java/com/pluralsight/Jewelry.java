package com.pluralsight;

public class Jewelry extends Asset {
    private double karat;

    public Jewelry(String name, double karat) {
        super(name, karat * 500);
        this.karat = karat;
    }

    @Override
    public double getValue() {
        return super.getValue();
    }
}
