package com.focusapp;
import java.sql.*;
import java.util.*;
import java.time.LocalDate;
public class SesionDAO {
    private final ConexionBD base;
    public SesionDAO(ConexionBD base){this.base=base;}
    private void asignar(PreparedStatement sentencia,Sesion sesion)throws SQLException{sentencia.setString(1,sesion.actividad());sentencia.setInt(2,sesion.minutos());sentencia.setString(3,sesion.fecha().toString());}
    public void insertar(Sesion sesion)throws SQLException{try(Connection conexion=base.conectar();PreparedStatement sentencia=conexion.prepareStatement("INSERT INTO sesiones(actividad,minutos,fecha) VALUES(?,?,?)")){asignar(sentencia,sesion);sentencia.executeUpdate();}}
    public List<Sesion> consultar()throws SQLException{List<Sesion> sesiones=new ArrayList<>();try(Connection conexion=base.conectar();PreparedStatement sentencia=conexion.prepareStatement("SELECT * FROM sesiones ORDER BY id");ResultSet resultado=sentencia.executeQuery()){while(resultado.next())sesiones.add(new Sesion(resultado.getLong("id"),resultado.getString("actividad"),resultado.getInt("minutos"),LocalDate.parse(resultado.getString("fecha"))));}return sesiones;}
    public boolean actualizar(Sesion sesion)throws SQLException{try(Connection conexion=base.conectar();PreparedStatement sentencia=conexion.prepareStatement("UPDATE sesiones SET actividad=?,minutos=?,fecha=? WHERE id=?")){asignar(sentencia,sesion);sentencia.setLong(4,sesion.id());return sentencia.executeUpdate()==1;}}
    public boolean eliminar(long id)throws SQLException{try(Connection conexion=base.conectar();PreparedStatement sentencia=conexion.prepareStatement("DELETE FROM sesiones WHERE id=?")){sentencia.setLong(1,id);return sentencia.executeUpdate()==1;}}
}
