package com.grupo.caderneta.config;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Abre ligações à base de dados SQLite guardada na pasta data. */
public final class DatabaseConfig {
    private static final String URL = "jdbc:sqlite:data/caderneta.db";
    private DatabaseConfig() {}

    public static Connection getConnection() throws SQLException {
        try { Files.createDirectories(Path.of("data")); }
        catch (Exception e) { throw new SQLException("Não foi possível preparar a pasta data.", e); }
        Connection c = DriverManager.getConnection(URL);
        try (var st = c.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON");
            st.execute("PRAGMA busy_timeout = 5000");
        }
        return c;
    }
}
