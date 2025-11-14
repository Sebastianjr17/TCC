package com.TCC.app.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "pedidos")
public class Pedido {

    @Id
    private String id;

    private String nombreCliente;
    private String correoCliente;  // Correo del cliente para buscar por este campo
    private String telefono;
    private String direccion;
    private String descripcion;
    private String fecha;
    private String estado;  // nuevo, asignado, en_camino, completado
    private String conductorAsignado; // correo del conductor asignado

    // Constructor vacío
    public Pedido() {}

    // Constructor con todos los campos
    public Pedido(String nombreCliente, String correoCliente, String telefono, String direccion, 
                  String descripcion, String fecha, String estado) {
        this.nombreCliente = nombreCliente;
        this.correoCliente = correoCliente;
        this.telefono = telefono;
        this.direccion = direccion;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.estado = estado;
    }

    // Métodos GET y SET
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }

    public String getCorreoCliente() { return correoCliente; }
    public void setCorreoCliente(String correoCliente) { this.correoCliente = correoCliente; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getConductorAsignado() { return conductorAsignado; }
    public void setConductorAsignado(String conductorAsignado) { this.conductorAsignado = conductorAsignado; }
}
