package com.example.cinema.service;

import com.example.cinema.entity.*;
import com.example.cinema.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ReservationService {
	private final ReservationRepository reservationRepository;
	private final ReservationSiegeRepository reservationSiegeRepository;
	private final SiegeRepository siegeRepository;
	private final SeanceRepository seanceRepository;
	private final UtilisateurRepository utilisateurRepository;

	public ReservationService(ReservationRepository rRepo, ReservationSiegeRepository rsRepo, SiegeRepository sRepo, SeanceRepository seRepo, UtilisateurRepository uRepo){
		this.reservationRepository = rRepo;
		this.reservationSiegeRepository = rsRepo;
		this.siegeRepository = sRepo;
		this.seanceRepository = seRepo;
		this.utilisateurRepository = uRepo;
	}

	// Création transactionnelle avec verrou pessimiste sur sièges
	@Transactional
	public Reservation createReservation(Long utilisateurId, Long seanceId, List<Long> siegeIds) {
		Utilisateur utilisateur = utilisateurRepository.findById(utilisateurId).orElseThrow();
		Seance seance = seanceRepository.findById(seanceId).orElseThrow();

		// Verrouiller les sièges sélectionnés
		List<Siege> sieges = siegeRepository.lockByIds(siegeIds);
		if (sieges.size() != siegeIds.size()) {
			throw new IllegalStateException("Certains sièges introuvables");
		}

		// Vérifier disponibilité : aucun des sièges ne doit être déjà réservé pour la séance
		List<Reservation> existing = reservationRepository.findAll(); // simple check: could be optimized
		Set<Long> siegesDejaReserves = existing.stream()
			.filter(r -> r.getSeance().getId().equals(seanceId))
			.flatMap(r -> r.getReservationSieges().stream())
			.map(rs -> rs.getSiege().getId())
			.collect(Collectors.toSet());
		for (Long sid : siegeIds) {
			if (siegesDejaReserves.contains(sid)) {
				throw new IllegalStateException("Siège déjà réservé: " + sid);
			}
		}

		int total = seance.getPrixCentimes() * siegeIds.size();
		Reservation reservation = new Reservation();
		reservation.setUtilisateur(utilisateur);
		reservation.setSeance(seance);
		reservation.setTotalCentimes(total);
		reservation.setStatut("CONFIRME");
		reservation.setReserveLe(LocalDateTime.now());
		reservation = reservationRepository.save(reservation);

		Set<ReservationSiege> rs = new HashSet<>();
		for (Long sid : siegeIds) {
			ReservationSiege rsi = new ReservationSiege();
			rsi.setId(new ReservationSiegeId(reservation.getId(), sid));
			rsi.setReservation(reservation);
			Siege s = sieges.stream().filter(x->x.getId().equals(sid)).findFirst().orElseThrow();
			rsi.setSiege(s);
			rs.add(rsi);
		}
		reservation.setReservationSieges(rs);
		reservationRepository.save(reservation);
		return reservation;
	}
}
