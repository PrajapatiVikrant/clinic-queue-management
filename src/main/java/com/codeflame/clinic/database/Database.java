
package com.codeflame.clinic.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.nio.file.Files;
import java.nio.file.Path;

public class Database {

    private static final String DB_URL =
            "jdbc:sqlite:data/clinic_queue.db";

    // Database connection establish karna
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    // Database aur patients table create karna
    public static void initializeDatabase() throws Exception {

        // Agar data folder nahi hai toh create karo
        Files.createDirectories(Path.of("data"));

        String createTable = """
                CREATE TABLE IF NOT EXISTS patients (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    token_number INTEGER NOT NULL,
                    patient_name TEXT NOT NULL,
                    age INTEGER NOT NULL,
                    mobile TEXT,
                    symptoms TEXT,
                    status TEXT DEFAULT 'WAITING',
                    queue_date TEXT DEFAULT (date('now')),
                    created_at TEXT DEFAULT (datetime('now')),
                    UNIQUE(queue_date, token_number)
                );
                """;

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {

            statement.execute(createTable);

            System.out.println("Database connected successfully!");
            System.out.println("Patients table created successfully!");
        }
    }
}
