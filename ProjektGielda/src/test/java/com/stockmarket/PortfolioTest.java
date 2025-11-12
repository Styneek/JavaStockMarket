package com.stockmarket;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PortfolioTest {
    private Portfolio portfolio;
    private Stock stockCDR;
    private Stock stockAPP;

    @BeforeEach
    void setUp() {
        portfolio = new Portfolio(1000.0);
        stockCDR = new Stock("CDR", "CD Projekt", 100.0);
        stockAPP = new Stock("APP", "Apple Inc.", 200.0);
    }

    @Test
    void testEmptyPortfolioState() {
        assertEquals(1000.0, portfolio.getCash());
        assertEquals(0, portfolio.getHoldingsCount());
        assertEquals(0.0, portfolio.calculateStockValue());
        assertEquals(1000.0, portfolio.calculateTotalValue());
        assertEquals(0, portfolio.getStockQuantity(stockCDR));
    }

    @Test
    void testAddingFirstStock() {
        portfolio.addStock(stockCDR, 10);

        assertEquals(1, portfolio.getHoldingsCount());
        assertEquals(10, portfolio.getStockQuantity(stockCDR));
        assertEquals(0, portfolio.getStockQuantity(stockAPP));
    }

    @Test
    void testAddingSameStockMultipleTimes() {
        portfolio.addStock(stockCDR, 10);
        portfolio.addStock(stockCDR, 5);

        assertEquals(1, portfolio.getHoldingsCount());
        assertEquals(15, portfolio.getStockQuantity(stockCDR));
    }

    @Test
    void testAddingDifferentStocks() {
        portfolio.addStock(stockCDR, 10);
        portfolio.addStock(stockAPP, 20);

        assertEquals(2, portfolio.getHoldingsCount());
        assertEquals(10, portfolio.getStockQuantity(stockCDR));
        assertEquals(20, portfolio.getStockQuantity(stockAPP));
    }

    @Test
    void testValueCalculations() {
        portfolio.addStock(stockCDR, 10);
        portfolio.addStock(stockAPP, 5);

        double stockValue = portfolio.calculateStockValue();
        double totalValue = portfolio.calculateTotalValue();

        assertEquals(2000.0, stockValue);
        assertEquals(3000.0, totalValue);
        assertEquals(1000.0, portfolio.getCash());
    }

    @Test
    void testAddingStockToFullPortfolio() {
        for (int i = 0; i < 10; i++) {
            Stock tempStock = new Stock("STK" + i, "Firma " + i, 10.0);
            portfolio.addStock(tempStock, 1);
        }

        assertEquals(10, portfolio.getHoldingsCount());

        portfolio.addStock(stockCDR, 5);

        assertEquals(10, portfolio.getHoldingsCount());
        assertEquals(0, portfolio.getStockQuantity(stockCDR));

        Stock stock5 = new Stock("STK5", "Inna nazwa", 0);
        portfolio.addStock(stock5, 9);

        assertEquals(10, portfolio.getHoldingsCount());
        assertEquals(10, portfolio.getStockQuantity(stock5));
    }
}