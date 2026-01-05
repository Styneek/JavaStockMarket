package com.stockmarket.persistence;

import com.stockmarket.logic.DataIntegrityException;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class FileDatabaseIntegrityTest {

    @Test
    void testLoad_ShouldThrowExceptionOnMismatchedQuantity() throws IOException {
        FileDatabase db = new FileDatabase();

        // ASSET deklaruje 15 sztuk, ale LOTy mają tylko 10 (Suma: 10)
        String content = "HEADER|CASH|1000.0\n" +
                "ASSET|SHARE|AAPL|15\n" +
                "LOT|2023-01-01|10|150.0";

        Path tempFile = Files.createTempFile("bad_portfolio", ".txt");
        Files.writeString(tempFile, content);

        assertThrows(DataIntegrityException.class, () -> {
            db.load(tempFile.toString());
        }, "Parser powinien rzucić DataIntegrityException, gdy ilości się nie zgadzają");
    }
}