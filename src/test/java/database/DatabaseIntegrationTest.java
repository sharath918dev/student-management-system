package database;

import org.junit.jupiter.api.Test;

import java.sql.Connection;

import static org.junit.jupiter.api.Assertions.*;

class DatabaseIntegrationTest {

    @Test
    void databaseConnection_shouldBeSuccessful() throws Exception {

        try (Connection connection = Database.getConnection()) {

            assertNotNull(connection);
            assertFalse(connection.isClosed());
        }
    }
}