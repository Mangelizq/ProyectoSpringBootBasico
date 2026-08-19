package com.ebac.modulo61.service;

import com.ebac.modulo61.model.DataBaseModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioAnotacion {

    @Autowired
    private DataBaseModel dataBaseModel;

    public String ejecutar() {
        return "Annotation Injection -> " + dataBaseModel.obtenerDatos();
    }
}
