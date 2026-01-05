package com.stockmarket.domain;

public class Currency extends Asset {
    private final double spreadRate;

    public Currency(String symbol, String name, double currentRate, double spreadRate) {
        super(symbol, name, currentRate);
        this.spreadRate = spreadRate;
    }

    @Override
    public double calculateValue(int quantity) {
        double bidPrice = getCurrentRate() * (1.0 - spreadRate);
        return bidPrice * quantity;
    }

    @Override
    public double calculatePurchaseCost(int quantity) {
        return (getCurrentRate() + spreadRate) * quantity;
    }

    @Override
    public AssetType getType() {
        return AssetType.CURRENCY;
    }
}