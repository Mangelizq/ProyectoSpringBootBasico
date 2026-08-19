package com.ebac.modulo61.figura;

import org.springframework.stereotype.Component;

@Component("cuadrado")
public class Cuadrado implements Figura {

    @Override
    public String describir() {
        return "Cuadrado seleccionado mediante @Qualifier";
    }
}
