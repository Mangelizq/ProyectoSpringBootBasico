package com.ebac.modulo61.service;

import com.ebac.modulo61.model.DataBaseModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioSetter {

    private DataBaseModel dataBaseModel;

    @Autowired
    public void setDataBaseModel(DataBaseModel dataBaseModel) {
        this.dataBaseModel = dataBaseModel;
    }

    public String ejecutar() {
        return "Setter Injection -> " + dataBaseModel.obtenerDatos();
    }
}
