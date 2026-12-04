
package br.com.printverse.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConnectionFactory {

    private ConnectionFactory() {}

    static {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver MariaDB não encontrado.", e);
        }
    }

    public static Connection getConnection() throws SQLException {

        String url = System.getenv().getOrDefault(
            "PRINTVERSE_DB_URL",
            "jdbc:mariadb://localhost:3306/printverse"
        );

        String user = System.getenv().getOrDefault(
            "PRINTVERSE_DB_USER", "root"
        );

        String pass = System.getenv().getOrDefault(
            "PRINTVERSE_DB_PASSWORD", ""
        );

        return DriverManager.getConnection(url, user, pass);
    }
}
