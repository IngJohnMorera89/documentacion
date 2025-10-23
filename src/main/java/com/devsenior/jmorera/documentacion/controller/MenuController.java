package com.devsenior.jmorera.documentacion.controller;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import com.devsenior.jmorera.documentacion.service.MenuService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired // Inyeccion de Dependencias

    private MenuService menuService;

    @GetMapping("/bienvenida")
    public Map<String, String> bienvenida(
            @RequestParam String nombre,
            @RequestParam(required = false, defaultValue = "spring boot") String curso) {

        return menuService.saludoDeBienvenida(nombre, curso);
    }

    @GetMapping("/introduccion")
    public Map<String, String> verIntroduccion() {
        return menuService.introduccionSpringboot();
    }

    @GetMapping("/concepto/{concepto}")
    public Map<String, String> verConcepto(@PathVariable String concepto) {
        return menuService.conceptosSpringboot(concepto);
    }

    @GetMapping("/starter/{starter}")
    public Map<String, String> verStarter(@PathVariable String starter) {
        return menuService.starterSpringboot(starter);
    }

    @PostMapping("/starter/comentario")
    public Map<String, String> agregarComentarioStarter(@RequestBody Map<String, String> datos) {

        // separamos datos
        String starter = datos.get("starter");
        String comentario = datos.get("comentario");

        // Llamada al servicio

        String resultado = menuService.comentariosPorStarter(starter, comentario);

        // Mapa de Respuestas

        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", resultado);
        respuesta.put("starter", starter);

        return respuesta;
    }

}
