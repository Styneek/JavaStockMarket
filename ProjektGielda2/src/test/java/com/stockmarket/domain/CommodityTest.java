package com.stockmarket.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CommodityTest {
    @Test
    void CalculatePurchaseCost_ShouldIgnoreStorageCost() {
        double price = 100.0;
        double storageFee = 0.1; // 10%
        var gold = new Commodity("GLD", "Gold", price, storageFee);

        double cost = gold.calculatePurchaseCost(5);

        assertEquals(500.0, cost, 0.001);
    }

    @Test
    void CalculatePurchaseCost_ShouldReturnZero_WhenQuantityIsZero() {
        var gold = new Commodity("GLD", "Gold", 100.0, 0.05);

        double cost = gold.calculatePurchaseCost(0);
        assertEquals(0.0, cost, 0.001);
    }

    @Test
    void CalculateValue_ShouldDeductStorageCost() {
        double price = 100.0;
        double storageFee = 0.2; // 20% kosztów magazynowania
        var oil = new Commodity("OIL", "Crude Oil", price, storageFee);

        double value = oil.calculateValue(10);

        assertEquals(800.0, value, 0.001);
    }

    @Test
    void CalculateValue_ShouldReturnFullValue_WhenStorageCostIsZero() {
        double price = 50.0;
        double noStorageFee = 0.0;
        var wheat = new Commodity("WHT", "Wheat", price, noStorageFee);

        double value = wheat.calculateValue(4);

        assertEquals(200.0, value, 0.001);
    }

    @Test
    void Constructor_ShouldPassSymbolToParent() {
        var silver = new Commodity("SLV", "Silver", 25.0, 0.01);

        assertEquals("SLV", silver.getSymbol());
    }
}