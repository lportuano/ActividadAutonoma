package com.itsqmet.controlador;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.net.Authenticator;

@Controller
@RequestMapping("/login")
public class loginController {

    @GetMapping
    public String login(){
        return "pages/login";
    }

    //redirigir por roles
    @GetMapping("/postLogin")
    public String dirigirPorRol(Authentication authenticator){
        //obtener el objeto usuario que acaba de iniciar secion
        User usuario = (User) authenticator.getPrincipal();
        //procesa la lista de roles o permisos que tiene el usuario
        String role = usuario.getAuthorities().stream()
                .map(grantedAuthority -> grantedAuthority.getAuthority())
                .findFirst()
                .orElse("");
        if (role.equals("ROLE_ADMIN")){
            return "redirect:/admin";
        } else if (role.equals("ROLE_BIBLIOTECARIO")) {
            return "redirect:/libros";
        } else if (role.equals("ROLE_ESTUDIANTE")) {
            return "redirect:/libros";
        }
        return "redirect:/login?error";
    }

}
