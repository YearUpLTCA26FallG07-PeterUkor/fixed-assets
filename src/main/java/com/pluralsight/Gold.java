package com.pluralsight;

public class Gold extends Asset {
    private double weight;

    public Gold(String name, double weight) {
        super(name, weight * 117.70);
        this.weight = weight;
    }

    @Override
    public double getValue() {
        return super.getValue();
    }
}
