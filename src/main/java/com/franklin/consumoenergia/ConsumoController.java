package com.franklin.consumoenergia.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ConsumoController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/calcular")
    public String calcular(

            @RequestParam String nome,

            @RequestParam double janeiro,
            @RequestParam double fevereiro,
            @RequestParam double marco,
            @RequestParam double abril,
            @RequestParam double maio,
            @RequestParam double junho,
            @RequestParam double julho,
            @RequestParam double agosto,
            @RequestParam double setembro,
            @RequestParam double outubro,
            @RequestParam double novembro,
            @RequestParam double dezembro,

            Model model
    ) {

        double total =
                janeiro +
                fevereiro +
                marco +
                abril +
                maio +
                junho +
                julho +
                agosto +
                setembro +
                outubro +
                novembro +
                dezembro;

        String mesMaior = "JANEIRO";
        String mesMenor = "DEZEMBRO";

        model.addAttribute("nome", nome);
        model.addAttribute("total", total);
        model.addAttribute("mesMaior", mesMaior);
        model.addAttribute("mesMenor", mesMenor);

        return "resultado";
    }
}