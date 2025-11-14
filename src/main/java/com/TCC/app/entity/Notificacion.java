package com.TCC.app.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "notificaciones")
public class Notificacion {

    @Id
    private String id;

    private String mensaje;
    private String canal;   // Email, SMS, Push…
    private String estado;  // Pendiente, Enviado
    private String fecha;   // texto simple (ej: 2024-11-15)

    public Notificacion() {}

    public Notificacion(String mensaje, String canal, String estado, String fecha) {
        this.mensaje = mensaje;
        this.canal = canal;
        this.estado = estado;
        this.fecha = fecha;
    }

    public String getId() { return id; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public String getCanal() { return canal; }
    public void setCanal(String canal) { this.canal = canal; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
}
