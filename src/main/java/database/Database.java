package database;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Database {

    private static final Properties properties = new Properties();

    static {
    String configFile = System.getProperty(
            "test.environment",
            "application.properties"
    );

    try (InputStream input = Database.class
            .getClassLoader()
            .getResourceAsStream(configFile)) {

        if (input == null) {
            throw new RuntimeException(
                    configFile + " not found."
            );
        }

        properties.load(input);

    } catch (IOException e) {
        throw new RuntimeException(
                "Failed to load database configuration.",
                e
        );
    }
}
    

    public static Connection getConnection() throws SQLException {

        String url = properties.getProperty("db.url");
        String username = properties.getProperty("db.username");
        String password = System.getenv("DB_PASSWORD");
        return DriverManager.getConnection(
                url,
                username,
                password
        );
    }
}