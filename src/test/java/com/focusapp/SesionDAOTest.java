package com.focusapp;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;
class SesionDAOTest {
 @TempDir Path carpeta;
 @Test void cicloCrud() throws Exception {
  Class.forName("org.sqlite.JDBC");
  ConexionBD base = new ConexionBD("jdbc:sqlite:"+carpeta.resolve("prueba.db"));
  base.inicializar(); SesionDAO dao = new SesionDAO(base);
  assertTrue(dao.consultar().isEmpty());
  dao.insertar(new Sesion(0,"Estudiar",25,LocalDate.of(2026,11,30)));
  Sesion s=dao.consultar().get(0); assertEquals("Estudiar",s.actividad());
  assertTrue(dao.actualizar(new Sesion(s.id(),"Java",45,s.fecha())));
  assertEquals(45,dao.consultar().get(0).minutos());
  assertTrue(dao.eliminar(s.id())); assertTrue(dao.consultar().isEmpty());
  assertFalse(dao.eliminar(s.id()));
 }
 @Test void rechazaDuracionInvalida(){assertThrows(IllegalArgumentException.class,()->new Sesion(0,"Java",0,LocalDate.now()));}
}