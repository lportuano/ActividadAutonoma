package com.itsqmet.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class IndexControlador {

    //get: Visualizar informacion - read
    //post: enviar o guardar informacion - create
    //PUT: modificar o actualizar la informacion - update
    //DELETE: eliminar informacion - delete

@GetMapping("/home")
    public String home() {
        return "index";
    }


    /*@GetMapping("/saludo")
    public String saludar(@RequestParam String nombre, Model model){
            model.addAttribute("nombre", nombre);
            return "index";
    }*/
}
