package com.focusapp;
import java.time.LocalDate;
public record Sesion(long id, String actividad, int minutos, LocalDate fecha) {
    public Sesion { if(actividad==null || actividad.isBlank() || minutos<1 || minutos>1440 || fecha==null) throw new IllegalArgumentException("Datos inválidos"); }
}
