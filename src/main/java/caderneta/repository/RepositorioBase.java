package com.grupo.caderneta.repository;

import com.grupo.caderneta.config.DatabaseConfig;
import java.sql.Connection;
import java.sql.SQLException;

/** Ponto comum de acesso à base de dados para os repositórios do projecto. */
public abstract class RepositorioBase {
    protected Connection abrirLigacao() throws SQLException {
        return DatabaseConfig.getConnection();
    }
}
