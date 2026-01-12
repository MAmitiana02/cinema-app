package com.example.cinema.controller;

import com.example.cinema.entity.Film;
import com.example.cinema.repository.FilmRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FilmController {

    private final FilmRepository filmRepository;

    public FilmController(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    @GetMapping("/films")
    public String listeFilms(Model model) {
        model.addAttribute("films", filmRepository.findAll());
        return "films"; // corresponds à films.html dans templates
    }
}
