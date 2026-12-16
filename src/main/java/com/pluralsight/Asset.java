package com.pluralsight;

public abstract class Asset implements Valuable {
    private String name;
    private double marketValue;

    // constructor
    public Asset(String name, double marketValue) {
        this.name = name;
        this.marketValue = marketValue;
    }

    public void setMarketValue(double marketValue) {
        this.marketValue = marketValue;
    }

    @Override
    public double getValue() {
        return marketValue;
    }
}
