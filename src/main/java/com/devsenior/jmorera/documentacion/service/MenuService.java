package com.devsenior.jmorera.documentacion.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service // maneja esta clase como un servicio
public class MenuService {

    private Map<String, List<String>> comentariosPorStarter = new HashMap<>();
    private Map<String, String> saludoDeBienvenida (String nombre, String curso){
        
        Map<String, String> saludo = new HashMap<>();
        saludo.put("mensaje " , " hola " + nombre + " Bienvenido al curso de " +   curso);
        return  saludo;


    }

    //Introduccion a Spring boot
    public Map<String, String> introduccionSpringboot(String concepto){
        Map<String, String> introduccion = new HashMap<>();

        introduccion.put("introduccion", "Bienvenido a este modulo de SpringBoot en donde conoceran sus mejoras en el desarrollo de Software en java");

        return introduccion;

    }
    

}
