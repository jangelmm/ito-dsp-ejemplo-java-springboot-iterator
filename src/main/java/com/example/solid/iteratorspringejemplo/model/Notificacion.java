package com.example.solid.iteratorspringejemplo.model;

public class Notificacion {
    private String mensaje;
    private boolean leida;

    public Notificacion(String mensaje, boolean leida) {
        this.mensaje = mensaje;
        this.leida = leida;
    }

    public String getMensaje() { return mensaje; }
    public boolean isLeida() { return leida; }
}