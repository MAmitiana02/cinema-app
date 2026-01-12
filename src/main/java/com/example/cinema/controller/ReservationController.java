package com.example.cinema.controller;

import com.example.cinema.entity.Reservation;
import com.example.cinema.service.ReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/reservations")
public class ReservationController {
	private final ReservationService reservationService;
	public ReservationController(ReservationService r){this.reservationService=r;}

	@GetMapping("/book")
	public String bookPage(@RequestParam Long seanceId, Model m){
		m.addAttribute("seanceId", seanceId);
		return "seances/book";
	}

	@PostMapping("/create")
	@ResponseBody
	public Reservation createReservation(@RequestParam Long seanceId, @RequestParam List<Long> siegeIds, Principal p){
		// utilisateur trouvé via nom d'utilisateur
		// simplified: mapping username -> utilisateurId omitted, assume 2L for demo
		Long utilisateurId = 2L;
		return reservationService.createReservation(utilisateurId, seanceId, siegeIds);
	}
}
