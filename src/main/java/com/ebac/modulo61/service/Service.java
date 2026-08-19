package com.ebac.modulo61.service;

import com.ebac.modulo61.model.DataBase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Service {

    private final DataBase dataBase;

    @Autowired
    public Service(DataBase dataBase) {
        this.dataBase = dataBase;
    }

    public String ejecutar() {
        return "Service -> " + dataBase.obtenerConexion();
    }
}
