package com.itsqmet.controlador;

import com.itsqmet.entity.Usuario;
import com.itsqmet.service.UsuarioServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioServices usuarioServices;

    //LEER
    @GetMapping
    public String listaUsuarios(Model model){
        List<Usuario> usuarios = usuarioServices.mostrarUsuarios();
        model.addAttribute("usuarios", usuarios);
        return "pages/usuarioLista";
    }

    //GUARDAR
    //primer paso ---> llamar al formulario
    @GetMapping("/formUsuario")
    public String formularioUsuario(Model model){
        Usuario usuario = new Usuario();
        model.addAttribute("usuario", usuario);
        return "pages/usuarioForm";
    }

    //segundo paso ---> enviar datos
    @PostMapping("/registrarUsuario")
    public String guardarUsuario(@Valid @ModelAttribute Usuario usuario){
        if (usuario.getId() != null){
            usuarioServices.actualizarUsuario(usuario.getId(), usuario);
        } else {
            usuarioServices.guardarUsuario(usuario);
        }
        return "redirect:/usuarios";
    }

    //Actualizar
    @GetMapping("/editarUsuario/{id}")
    public String actualizarUsuario(@PathVariable Long id, Model model){
        Optional<Usuario> usuario = usuarioServices.buscarUsuarioById(id);
        model.addAttribute("usuario", usuario);
        return "pages/usuarioForm";
    }

    //Eliminar
    @DeleteMapping("/eliminarUsuario/{id}")
    public String eliminarUsuario(@PathVariable Long id){
        usuarioServices.eliminarUsuario(id);
        return "redirect:/usuarios";
    }
}