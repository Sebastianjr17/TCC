package com.TCC.app.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "rutas")
public class Ruta {

    @Id
    private String id;

    private String nombre;
    private List<String> paradas;

    public Ruta() {}

    public Ruta(String nombre, List<String> paradas) {
        this.nombre = nombre;
        this.paradas = paradas;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<String> getParadas() {
        return paradas;
    }
    public void setParadas(List<String> paradas) {
        this.paradas = paradas;
    }
}
