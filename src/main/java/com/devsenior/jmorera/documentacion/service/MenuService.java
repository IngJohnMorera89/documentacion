package com.devsenior.jmorera.documentacion.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service // maneja esta clase como un servicio
public class MenuService {

    private Map<String, List<String>> comentariosPorStarter = new HashMap<>();

    public Map<String, String> saludoDeBienvenida(String nombre, String curso) {

        Map<String, String> saludo = new HashMap<>();
        saludo.put("mensaje ", " hola " + nombre + " Bienvenido al curso de " + curso);
        return saludo;

    }

    // Introduccion a Spring boot
    public Map<String, String> introduccionSpringboot() {
        Map<String, String> introduccion = new HashMap<>();

        introduccion.put("introduccion",
                "Bienvenido a este modulo de SpringBoot en donde conoceran sus mejoras en el desarrollo de Software en java");

        return introduccion;

    }

    public Map<String, String> conceptosSpringboot(String concepto) {

        Map<String, String> respuesta = new HashMap<>();

        switch (concepto.trim().toLowerCase()) {
            case "ioc":

                respuesta.put("concepto", "inversión de Control");
                respuesta.put("explicacion", "Es un principio donde el framework controla el flujo de la aplicación"
                        + "no el programa, Spring crea y gestiona los objetos por ti");

                break;

            case "bean":

                respuesta.put("concepto", "bean");
                respuesta.put("explicacion", "un bean es un objeto gestionado por Spring Boot el contenedor de "
                        + "Spring se encarga de crear, configurar y destuir stos objetos");

                break;

            case "mvc":
                respuesta.put("concepto", "MVC - Modelo Vista Controlador");
                respuesta.put("explicacion", "Es un patrón de arquitectura que separa la aplicacion en tres capas");

                break;

            case "rest":
                respuesta.put("concepto", "REST -> Representational state transfer");
                respuesta.put("explicacion", "es un estilo de arquitectura para crear apis web usando http ");

                break;

            default:
                respuesta.put("error", "El concepto no fue encontrado");
                break;
        }

        return respuesta;
    }

    // comentario por Starter

    public String comentariosPorStarter(String starter, String comentario) {

        Map<String, String> info = starterSpringboot(starter);

        if (info.containsKey("No encontrado")) {
            return "starter no fué encontrado";
        } else {
            if (!comentariosPorStarter.containsKey(starter)) {
                comentariosPorStarter.put(starter, new ArrayList<>());
            }
            comentariosPorStarter.get(starter).add(comentario);
            return "Comentario fué agregado exitosamente";
        }

    }

    public Map<String, String> starterSpringboot(String starter) {
        Map<String, String> info = new HashMap<>();

        switch (starter.trim().toLowerCase()) {
            case "web":
                info.put("starter", "spring-boot-starter-web");
                info.put("proposito", "Para crear aplicaciones web y Apis Rest");
                info.put("incluye", "spring MVC tomcat embebido, Jackson para los JSON");

                break;

            case "devtools":
                info.put("starter", "spring-boot-devtools");
                info.put("poposito", "Herramienta de desarrollo para mejorar la productividad");
                info.put("uso", "Reinicia la palicacion a penas detecta un cambio");

            default:
                info.put("No encontrado", "La opción que se envió no está en el sistema");
                break;
        }
        return info;
    }

    public Map<String, String> glosarioDePalabras(String palabra) {
        Map<String, String> definicion = new HashMap<>();

        switch (palabra.trim().toLowerCase()) {
            case "controller":
                definicion.put("termino", "@Controller / @RestController");
                definicion.put("definición",
                        "anotación que marca una clase como controlador que maneja peticiones http");

                break;

            case "Service":

                definicion.put("termino", "@Service");
                definicion.put("definición", "Anota una clase como un servicio que contiene una logica de negocio");

            default:
                definicion.put("Error", "Palabra No encontrada en el glorario");
                break;
        }
        return definicion;

    }
}
