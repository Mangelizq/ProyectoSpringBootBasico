package com.ebac.modulo61.service;

import com.ebac.modulo61.model.DataBaseModel;
import org.springframework.stereotype.Service;

@Service
public class ServicioConstructor {

    private final DataBaseModel dataBaseModel;

    public ServicioConstructor(DataBaseModel dataBaseModel) {
        this.dataBaseModel = dataBaseModel;
    }

    public String ejecutar() {
        return "Constructor Injection -> " + dataBaseModel.obtenerDatos();
    }
}
