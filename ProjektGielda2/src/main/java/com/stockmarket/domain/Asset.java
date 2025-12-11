package com.stockmarket.domain;

import java.util.Objects;

public abstract class Asset {
    private final String symbol;
    private final String name;
    private final double currentRate;

    public Asset(String symbol, String name, double currentRate) {
        this.symbol = symbol;
        this.name = name;
        this.currentRate = currentRate;
    }

    public String getSymbol() {
        return symbol;
    }

    public double getCurrentRate() {
        return currentRate;
    }

    public abstract double calculateValue(int quantity);

    public abstract double calculatePurchaseCost(int quantity);

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Asset asset = (Asset) o;
        return Objects.equals(symbol, asset.symbol);
    }

    @Override
    public int hashCode() {
        return Objects.hash(symbol);
    }
}