package com.stockmarket.logic;

import com.stockmarket.domain.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderPriorityTest {

    @Test
    void testOrderPriority_BetterPriceFirst() {
        Portfolio portfolio = new Portfolio(1000.0);

        // Zlecenie A: Cena 100 PLN
        Order orderA = new Order("AAPL", 100.0, 5, TransactionType.BUY);
        // Zlecenie B: Cena 105 PLN (atrakcyjniejsze dla kupującego)
        Order orderB = new Order("AAPL", 105.0, 5, TransactionType.BUY);

        portfolio.addOrder(orderA);
        portfolio.addOrder(orderB);

        // Na szczycie (peek) musi być Zlecenie B
        assertEquals(105.0, portfolio.getOrderBook().peek().getLimitPrice(),
                "Zlecenie z wyższą ceną (105) musi być na szczycie kolejki");
    }
}