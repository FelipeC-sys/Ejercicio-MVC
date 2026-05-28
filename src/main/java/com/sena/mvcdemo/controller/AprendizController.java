package com.sena.mvcdemo.controller;

import com.sena.mvcdemo.model.Aprendiz;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class AprendizController {

    @GetMapping("/aprendices")
    public String mostrarAprendices(Model model) {

        List<Aprendiz> lista = new ArrayList<>();

        lista.add(new Aprendiz("Pipe", "pipe@gmail.com"));
        lista.add(new Aprendiz("Majito", "majito@gmail.com"));
        lista.add(new Aprendiz("Carlos", "carlos@gmail.com"));

        model.addAttribute("aprendices", lista);

        return "aprendices";
    }
}