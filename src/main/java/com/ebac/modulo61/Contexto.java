package com.ebac.modulo61;

import com.ebac.modulo61.figura.Figura;
import com.ebac.modulo61.model.DataBase;
import com.ebac.modulo61.service.ServicioAnotacion;
import com.ebac.modulo61.service.ServicioConstructor;
import com.ebac.modulo61.service.ServicioSetter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Contexto implements CommandLineRunner {

    private final ServicioSetter servicioSetter;
    private final ServicioConstructor servicioConstructor;
    private final ServicioAnotacion servicioAnotacion;
    private final DataBase dataBase;
    private final com.ebac.modulo61.service.Service service;
    private final Figura figuraPrincipal;
    private final Figura cuadrado;

    public Contexto(
            ServicioSetter servicioSetter,
            ServicioConstructor servicioConstructor,
            ServicioAnotacion servicioAnotacion,
            DataBase dataBase,
            com.ebac.modulo61.service.Service service,
            Figura figuraPrincipal,
            @Qualifier("cuadrado") Figura cuadrado) {
        this.servicioSetter = servicioSetter;
        this.servicioConstructor = servicioConstructor;
        this.servicioAnotacion = servicioAnotacion;
        this.dataBase = dataBase;
        this.service = service;
        this.figuraPrincipal = figuraPrincipal;
        this.cuadrado = cuadrado;
    }

    @Override
    public void run(String... args) {
        System.out.println("=== TIPOS DE INYECCIÓN ===");
        System.out.println("=== INYECCIÓN POR SETTER ===");
        System.out.println(servicioSetter.ejecutar());
        System.out.println("=== INYECCIÓN POR CONSTRUCTOR ===");
        System.out.println(servicioConstructor.ejecutar());
        System.out.println("=== INYECCIÓN POR ANOTACIÓN ===");
        System.out.println(servicioAnotacion.ejecutar());

        System.out.println("=== CONFIGURACIÓN Y BEANS ===");
        System.out.println(dataBase.obtenerConexion());
        System.out.println(service.ejecutar());

        System.out.println("=== FIGURAS ===");
        System.out.println(figuraPrincipal.describir());
        System.out.println(cuadrado.describir());
    }
}
