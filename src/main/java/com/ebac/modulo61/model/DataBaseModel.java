package com.ebac.modulo61.model;

import org.springframework.stereotype.Repository;

@Repository
public class DataBaseModel {

    public String obtenerDatos() {
        return "Datos obtenidos desde la base de datos simulada";
    }
}
