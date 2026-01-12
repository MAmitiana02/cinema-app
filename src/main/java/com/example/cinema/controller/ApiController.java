package com.example.cinema.controller;

import com.example.cinema.entity.Siege;
import com.example.cinema.entity.Film;
import com.example.cinema.repository.SiegeRepository;
import com.example.cinema.repository.FilmRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {
	private final SiegeRepository siegeRepository;
	private final FilmRepository filmRepository;
	public ApiController(SiegeRepository sRepo, FilmRepository fRepo){ this.siegeRepository=sRepo; this.filmRepository=fRepo; }

	@GetMapping("/seances/{id}/sieges")
	public List<Siege> getSiegesBySeance(@PathVariable Long id){
		// retourne tous les sièges de la salle de la séance
		// récupération simplifiée : trouver la seance via repo dans un contrôleur plus complet
		return siegeRepository.findAll(); // placeholder minimal
	}

	@GetMapping("/films")
	public List<Film> searchFilms(@RequestParam(name="q", required=false) String q){
		if (q==null || q.isBlank()) return filmRepository.findAll();
		return filmRepository.searchByTitre(q);
	}
}
