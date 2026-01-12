package com.example.cinema.controller;

import com.example.cinema.entity.Utilisateur;
import com.example.cinema.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/auth")
public class AuthController {
	private final UserService userService;
	private final Logger logger = LoggerFactory.getLogger(AuthController.class);

	public AuthController(UserService userService){this.userService=userService;}

	@GetMapping("/inscription")
	public String inscriptionForm(Model m){
		m.addAttribute("utilisateur", new Utilisateur());
		return "auth/inscription";
	}

	@PostMapping("/inscription")
	public String doInscription(@Valid @ModelAttribute("utilisateur") Utilisateur utilisateur, BindingResult br, RedirectAttributes ra){
		if(br.hasErrors()){
			logger.info("Erreur validation inscription: {}", br.getAllErrors());
			return "auth/inscription";
		}
		Utilisateur saved = userService.register(utilisateur, "USER");
		// si l'utilisateur retourné existe déjà, indiquer le cas
		if(saved.getId() != null && saved.getNomUtilisateur().equals(utilisateur.getNomUtilisateur())){
			ra.addFlashAttribute("inscrit", true);
			return "redirect:/auth/login";
		}
		// fallback
		ra.addFlashAttribute("inscrit", true);
		return "redirect:/auth/login";
	}

	@GetMapping("/login")
	public String login(){ return "auth/login"; }
}
