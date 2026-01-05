package com.stockmarket.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AssetTest {
    private static class AssetStub extends Asset {
        public AssetStub(String symbol, String name, double currentRate) {
            super(symbol, name, currentRate);
        }

        @Override
        public AssetType getType() { return AssetType.SHARE; } // Możesz zwrócić dowolny typ dla testu

        @Override
        public double calculateValue(int quantity) { return 0; }

        @Override
        public double calculatePurchaseCost(int quantity) { return 0; }
    }

    @Test
    void Constructor_ShouldSetSymbol() {
        var asset = new AssetStub("AAPL", "Apple Inc.", 150.0);

        assertEquals("AAPL", asset.getSymbol());
    }

    @Test
    void Constructor_ShouldSetCurrentRate() {
        var asset = new AssetStub("AAPL", "Apple Inc.", 150.0);

        assertEquals(150.0, asset.getCurrentRate());
    }

    @Test
    void Equals_ShouldReturnTrue_WhenSymbolsAreIdentical() {
        var asset1 = new AssetStub("TSLA", "Tesla", 200.0);
        var asset2 = new AssetStub("TSLA", "Tesla Inc", 205.0);

        assertTrue(asset1.equals(asset2));
    }

    @Test
    void Equals_ShouldReturnFalse_WhenSymbolsAreDifferent() {
        var asset1 = new AssetStub("TSLA", "Tesla", 200.0);
        var asset2 = new AssetStub("MSFT", "Microsoft", 200.0);

        assertFalse(asset1.equals(asset2));
    }

    @Test
    void Equals_ShouldReturnFalse_WhenComparingToNull() {
        var asset = new AssetStub("TSLA", "Tesla", 200.0);

        assertFalse(asset.equals(null));
    }

    @Test
    void HashCode_ShouldBeIdentical_WhenSymbolsAreIdentical() {
        var asset1 = new AssetStub("BTC", "Bitcoin", 50000.0);
        var asset2 = new AssetStub("BTC", "Bitcoin", 50000.0);

        assertEquals(asset1.hashCode(), asset2.hashCode());
    }
}