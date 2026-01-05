package com.stockmarket.persistence;

import com.stockmarket.logic.DataIntegrityException;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class FileDatabaseTest {

    @Test
    void shouldThrowExceptionWhenQuantitiesAreInconsistent() throws IOException {
        FileDatabase db = new FileDatabase();

        // Symulacja uszkodzonego pliku: ASSET deklaruje 15 sztuk, ale LOTy mają tylko 10
        String corruptedContent = "HEADER|CASH|5000.0\n" +
                "ASSET|SHARE|AAPL|15\n" +
                "LOT|2023-01-01|10|150.0";

        Path tempFile = Files.createTempFile("corrupted_data", ".txt");
        Files.writeString(tempFile, corruptedContent);

        // Sprawdzamy, czy parser rzuci Twój własny wyjątek
        assertThrows(DataIntegrityException.class, () -> {
            db.load(tempFile.toString());
        }, "Parser powinien wykryć różnicę między 15 a 10 sztukami");
    }
}