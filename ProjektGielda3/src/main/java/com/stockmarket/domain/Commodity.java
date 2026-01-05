package com.stockmarket.domain;

public class Commodity extends Asset {
    private final double storageCostRate;

    public Commodity(String symbol, String name, double currentRate, double storageCostRate) {
        super(symbol, name, currentRate);
        this.storageCostRate = storageCostRate;
    }

    @Override
    public double calculateValue(int quantity) {
        double rawValue = getCurrentRate() * quantity;
        return rawValue * (1.0 - storageCostRate);
    }

    @Override
    public double calculatePurchaseCost(int quantity) {
        return getCurrentRate() * quantity;
    }
    @Override
    public AssetType getType() {
        return AssetType.COMMODITY;
    }
}