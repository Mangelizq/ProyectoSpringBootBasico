package com.ebac.modulo61.figura;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component("circulo")
public class Circulo implements Figura {

    @Override
    public String describir() {
        return "Círculo seleccionado como Figura principal";
    }
}
