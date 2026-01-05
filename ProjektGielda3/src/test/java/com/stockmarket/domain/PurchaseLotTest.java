package com.stockmarket.domain;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class PurchaseLotTest {

    @Test
    void shouldCorrectlyReduceQuantity() {
        PurchaseLot lot = new PurchaseLot(LocalDate.now(), 100.0, 50);

        lot.setQuantity(lot.getQuantity() - 20);

        assertEquals(30, lot.getQuantity());
    }
}