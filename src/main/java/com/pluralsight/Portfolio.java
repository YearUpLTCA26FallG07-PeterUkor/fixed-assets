package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class Portfolio implements Valuable {
    private String name;
    private String owner;
    private List<Valuable> assets;

    // constructor
    public Portfolio(String name, String owner) {
        this.name = name;
        this.owner = owner;
        this.assets = new ArrayList<>();
    }

    public void add(Valuable asset) {
        assets.add(asset);
    }

    // calculate the total value of all assets
    @Override
    public double getValue() {
        double value = 0;

        for (Valuable asset : assets) {
            value += asset.getValue();
        }
        return value;
    }
}
