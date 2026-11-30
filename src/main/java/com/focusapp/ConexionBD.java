package com.focusapp;
import java.sql.*;
public class ConexionBD {
    private final String url;
    public ConexionBD(String url){this.url=url;}
    public Connection conectar() throws SQLException {return DriverManager.getConnection(url);}
    public void inicializar() throws SQLException {try(Connection conexion=conectar(); Statement sentencia=conexion.createStatement()){sentencia.execute("CREATE TABLE IF NOT EXISTS sesiones(id INTEGER PRIMARY KEY AUTOINCREMENT, actividad TEXT NOT NULL, minutos INTEGER NOT NULL CHECK(minutos BETWEEN 1 AND 1440), fecha TEXT NOT NULL)");}}
}
