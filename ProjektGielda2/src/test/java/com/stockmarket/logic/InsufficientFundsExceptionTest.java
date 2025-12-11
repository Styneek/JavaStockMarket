package com.stockmarket.logic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InsufficientFundsExceptionTest {

    @Test
    void Constructor_ShouldSetMessageCorrectly() {
        String expectedMessage = "Nie masz wystarczającej liczby środków, aby kupić te akcje.";

        var exception = new InsufficientFundsException(expectedMessage);
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void Exception_ShouldBeInstance_OfRuntimeException() {
        var exception = new InsufficientFundsException("test");
        assertTrue(exception instanceof RuntimeException);
    }
}