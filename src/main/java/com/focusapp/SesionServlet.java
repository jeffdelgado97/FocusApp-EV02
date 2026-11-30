package com.focusapp;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.nio.file.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

@WebServlet(urlPatterns = "/sesiones", loadOnStartup = 1)
public class SesionServlet extends HttpServlet {
    private SesionDAO dao;
    @Override public void init() throws ServletException {
        try {
            Class.forName("org.sqlite.JDBC");
            Path carpeta = Path.of(System.getProperty("user.home"), ".focusapp-web");
            Files.createDirectories(carpeta);
            ConexionBD base = new ConexionBD("jdbc:sqlite:" + carpeta.resolve("focusapp.db"));
            base.inicializar();
            dao = new SesionDAO(base);
        } catch (Exception e) { throw new ServletException("No se pudo iniciar la base de datos", e); }
    }
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        mostrar(req, resp);
    }
    private void mostrar(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            List<Map<String,Object>> filas = new ArrayList<>();
            for (Sesion s : dao.consultar()) {
                filas.add(Map.of("id",s.id(),"actividad",s.actividad(),"minutos",s.minutos(),"fecha",s.fecha().toString()));
            }
            req.setAttribute("sesiones", filas);
            req.setAttribute("hoy", LocalDate.now().toString());
            req.getRequestDispatcher("/WEB-INF/sesiones.jsp").forward(req, resp);
        } catch (SQLException e) { throw new ServletException("Error de consulta", e); }
    }
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            String accion = req.getParameter("accion");
            if ("eliminar".equals(accion)) {
                if (!dao.eliminar(id(req))) throw new IllegalArgumentException();
            } else if ("crear".equals(accion) || "actualizar".equals(accion)) {
                String actividad = req.getParameter("actividad");
                if (actividad == null || actividad.length() > 150) throw new IllegalArgumentException();
                Sesion sesion = new Sesion("crear".equals(accion) ? 0 : id(req), actividad.strip(), Integer.parseInt(req.getParameter("minutos")), LocalDate.parse(req.getParameter("fecha")));
                if ("crear".equals(accion)) dao.insertar(sesion);
                else if (!dao.actualizar(sesion)) throw new IllegalArgumentException();
            } else throw new IllegalArgumentException();
            resp.sendRedirect(req.getContextPath() + "/sesiones");
        } catch (IllegalArgumentException | java.time.DateTimeException | NullPointerException e) {
            resp.setStatus(400); req.setAttribute("error", "Datos inválidos o sesión inexistente. Revise los campos."); mostrar(req,resp);
        } catch (SQLException e) { throw new ServletException("Error al guardar los datos", e); }
    }
    private long id(HttpServletRequest req) {
        long id = Long.parseLong(req.getParameter("id"));
        if (id <= 0) throw new IllegalArgumentException();
        return id;
    }
}
