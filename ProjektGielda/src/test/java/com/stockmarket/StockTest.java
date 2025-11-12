package com.stockmarket;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StockTest {

    @Test
    void testStockCreationAndGetters() {
        Stock stock = new Stock("CDR", "CD Projekt", 120.50);

        assertEquals("CDR", stock.getSymbol());
        assertEquals("CD Projekt", stock.getName());
        assertEquals(120.50, stock.getInitialPrice());
    }

    @Test
    void testEqualsBasedOnSymbol() {
        Stock stock1 = new Stock("CDR", "CD Projekt", 120.50);
        Stock stock2 = new Stock("CDR", "CD PROJEKT S.A.", 150.00);
        Stock stock3 = new Stock("APP", "Apple Inc.", 200.00);

        assertTrue(stock1.equals(stock2));
        assertFalse(stock1.equals(stock3));
        assertTrue(stock1.equals(stock1));
        assertFalse(stock1.equals(null));
        assertFalse(stock1.equals("Jakiś inny obiekt"));
    }

    @Test
    void testHashCodeBasedOnSymbol() {
        Stock stock1 = new Stock("CDR", "CD Projekt", 120.50);
        Stock stock2 = new Stock("CDR", "CD PROJEKT S.A.", 150.00);
        Stock stock3 = new Stock("APP", "Apple Inc.", 200.00);

        assertEquals(stock1.hashCode(), stock2.hashCode());
        assertNotEquals(stock1.hashCode(), stock3.hashCode());
    }
}