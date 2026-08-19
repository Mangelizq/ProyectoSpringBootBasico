package com.ebac.modulo61.model;

public class DataBase {

    private final String descripcion;

    public DataBase(String descripcion) {
        this.descripcion = descripcion;
    }

    public String obtenerConexion() {
        return descripcion + ": conexión generada correctamente";
    }
}
