package com.application.config;
import javafx.application.Platform;
import javafx.scene.control.Alert;

import java.sql.*;


// Handles database(H2) connections, initialization and query execution
public class DatabaseHandler
{
    private static Connection connection;
    // JDBC driver name and database URL
    static final String JDBC_DRIVER = "org.h2.Driver";
    static final String DB_URL = "jdbc:h2:~/AppData/Local/Narayanan_Guard/bin/ng";
    // Database credentials
    static final String USER = "sa";
    static final String PASS = "";

    static {
        init();
    }

    // Make connection
    private static void init() {
        try {
            // STEP 1: Register JDBC driver
            Class.forName(JDBC_DRIVER);
            //STEP 2: Open a connection
            connection = DriverManager.getConnection(DB_URL, USER, PASS);
            System.out.println("Database connected!");
            initializeTables();
        } catch (Exception e) {
            System.out.println("Can't connect to database");
            e.printStackTrace();
            Platform.runLater(() -> {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText("Storage denied");
                alert.showAndWait();
            });
        }
    }
    // Make tables if they don't exist
    private static void initializeTables() {
        try {
            Statement statement=connection.createStatement();
            // credentials table
            String credentials = "CREATE TABLE IF NOT EXISTS credentials " +
                    "(c_key VARCHAR(255) PRIMARY KEY, " +
                    "c_value VARCHAR(255))";
            statement.execute(credentials);

            // ciphers table
            String ciphers="CREATE TABLE IF NOT EXISTS ciphers " +
                    "(id VARCHAR(64) PRIMARY KEY, " +
                    "type VARCHAR(20), " +
                    "name VARCHAR(100), " +
                    "path VARCHAR(1000), " +
                    "extension VARCHAR(20), " +
                    "encryption VARCHAR(20), " +
                    "password BOOLEAN, " +
                    "fingerprint BOOLEAN, " +
                    "date DATE)";
            statement.execute(ciphers);

            // deciphers table
            String deciphers="CREATE TABLE IF NOT EXISTS deciphers " +
                    "(id VARCHAR(64) PRIMARY KEY, " +
                    "type VARCHAR(20), " +
                    "name VARCHAR(100), " +
                    "path VARCHAR(1000), " +
                    "date DATE)";
            statement.execute(deciphers);

            System.out.println("Tables initialized");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }




    public static ResultSet executeQuery(String query) {
        try {
            Statement statement=connection.createStatement();
            return statement.executeQuery(query);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void execute(String query) {
        try {
            Statement statement=connection.createStatement();
            statement.execute(query);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    // Close the database connection just before application exits
    public static void closeConnection() {
        try {
            if(connection!=null)
                connection.close();
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
