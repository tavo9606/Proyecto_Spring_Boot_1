package co.edu.sena.proyecto.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    public AuthController() {
        System.out.println("======= CONTROLLER CARGADO =======");
    }

    @GetMapping("/")
    public String inicio() {
        return "html/formulario";
    }

    @GetMapping("/login")
    public String login(
            @RequestParam(value = "error",  required = false) String error,
            @RequestParam(value = "logout", required = false) String logout,
            Model model) {

        if (error  != null) model.addAttribute("errorMsg",  "Usuario o contraseña incorrectos.");
        if (logout != null) model.addAttribute("logoutMsg", "Sesión cerrada correctamente.");

        return "html/formulario";
    }

    @GetMapping("/panel_medico")
    public String panelMedico() {
        return "html/panel_medico";
    }

    @GetMapping("/panel_enfermero")
    public String panelEnfermero() {
        return "html/panel_enfermero";
    }

    @GetMapping("/panel_paciente")
    public String panelPaciente() {
        return "html/panel_paciente";
    }

    @GetMapping("/panel_admin")
    public String panelAdmin() {
        return "html/panel_admin";
    }
}