package com.barberia.controller;

import com.barberia.model.Reserva;
import com.barberia.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ReservaController {

    @Autowired
    private ReservaService service;

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("reserva", new Reserva());
        return "index";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Reserva reserva) {
        service.guardar(reserva);
        return "redirect:/lista";
    }

    @GetMapping("/lista")
    public String listar(Model model) {
        model.addAttribute("reservas", service.listar());
        return "lista";
    }
}