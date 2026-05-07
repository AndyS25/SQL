package ru.netology.web.data;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;

import lombok.SneakyThrows;

public class SQLHelper {
    private static final QueryRunner QUERY_RUNNER = new QueryRunner();

    private SQLHelper() {
    }

    private static Connection getConn() throws SQLException {
        return DriverManager.getConnection(System.getProperty("db.url"), "app", "pass");
    }

    @SneakyThrows
    public static String getVerificationCode() {
        var requestSQL = "SELECT code FROM auth_codes ORDER BY created DESC LIMIT 1";

        try (var conn = getConn()) {
            return QUERY_RUNNER.query(conn, requestSQL, new ScalarHandler<>());
        }
    }

    @SneakyThrows
    public static void cleanDataBase() {
        try (var connection = getConn()) {
            QUERY_RUNNER.execute(connection, "DELETE FROM auth_codes");
            QUERY_RUNNER.execute(connection, "DELETE FROM card_transactions");
            QUERY_RUNNER.execute(connection, "DELETE FROM cards");
            QUERY_RUNNER.execute(connection, "DELETE FROM users");
        }
    }

    @SneakyThrows
    public static void cleanAuthCodes() {
        try (var connection = getConn()) {
            QUERY_RUNNER.execute(connection, "DELETE FROM auth_codes");
        }
    }
}
