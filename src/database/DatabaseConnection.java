package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // nama file database-nya: contacts.db (akan dibuat di folder project)
    private static final String URL = "jdbc:sqlite:contacts.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
