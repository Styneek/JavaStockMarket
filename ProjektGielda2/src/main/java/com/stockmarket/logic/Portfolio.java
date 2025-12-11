package com.stockmarket.logic;

import com.stockmarket.domain.Asset;
import java.util.ArrayList;
import java.util.List;

public class Portfolio {
    private static class AssetHolding {
        private final Asset asset;
        private int quantity;

        public AssetHolding(Asset asset, int quantity) {
            this.asset = asset;
            this.quantity = quantity;
        }
    }

    private double cash;
    private final List<AssetHolding> holdings;

    public Portfolio(double initialCash) {
        this.cash = initialCash;
        this.holdings = new ArrayList<>();
    }

    public void buyAsset(Asset asset, int quantity) {
        double totalCost = asset.calculatePurchaseCost(quantity);

        if (cash < totalCost) {
            throw new InsufficientFundsException("Not enough cash to buy " + asset.getSymbol() + ". Cost: " + totalCost + ", Cash: " + cash);
        }

        cash -= totalCost;
        addOrUpdateHolding(asset, quantity);
    }

    private void addOrUpdateHolding(Asset asset, int quantity) {
        for (AssetHolding holding : holdings) {
            if (holding.asset.equals(asset)) {
                holding.quantity += quantity;
                return;
            }
        }
        holdings.add(new AssetHolding(asset, quantity));
    }

    public double calculateTotalPortfolioValue() {
        double holdingsValue = 0.0;

        for (AssetHolding holding : holdings) {
            holdingsValue += holding.asset.calculateValue(holding.quantity);
        }

        return cash + holdingsValue;
    }

    public double getCash() {
        return cash;
    }

    public int getAssetQuantity(Asset asset) {
        for (AssetHolding holding : holdings) {
            if (holding.asset.equals(asset)) {
                return holding.quantity;
            }
        }
        return 0;
    }
}