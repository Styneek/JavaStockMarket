package com.stockmarket.domain;

public class Share extends Asset {
    private final double handlingFee;

    public Share(String symbol, String name, double currentRate, double handlingFee) {
        super(symbol, name, currentRate);
        this.handlingFee = handlingFee;
    }

    @Override
    public double calculateValue(int quantity) {
        return getCurrentRate() * quantity;
    }

    @Override
    public double calculatePurchaseCost(int quantity) {
        return (getCurrentRate() * quantity) + handlingFee;
    }

    @Override
    public AssetType getType() {
        return AssetType.SHARE;
    }
}