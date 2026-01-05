package com.stockmarket.logic;

import com.stockmarket.domain.Order;
import com.stockmarket.domain.TransactionType;
import org.junit.jupiter.api.Test;
import java.util.PriorityQueue;
import static org.junit.jupiter.api.Assertions.*;

class OrderComparatorTest {

    @Test
    void shouldPrioritizeHigherPriceInOrderBook() {
        // Tworzymy kolejkę z Twoim komparatorem
        PriorityQueue<Order> orderBook = new PriorityQueue<>(11, new OrderComparator());

        // Zlecenie A: Cena 100 PLN
        Order orderA = new Order("AAPL", 100.0, 10, TransactionType.BUY);
        // Zlecenie B: Cena 105 PLN (atrakcyjniejsze)
        Order orderB = new Order("AAPL", 105.0, 10, TransactionType.BUY);

        orderBook.add(orderA);
        orderBook.add(orderB);

        // Zlecenie B powinno być pierwsze (HEAD)
        assertEquals(105.0, orderBook.peek().getLimitPrice(),
                "Zlecenie z ceną 105 powinno być przed zleceniem z ceną 100");
    }
}