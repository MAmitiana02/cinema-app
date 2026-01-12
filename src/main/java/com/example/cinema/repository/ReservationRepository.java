package com.example.cinema.repository;
import com.example.cinema.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
	List<Reservation> findByUtilisateurId(Long utilisateurId);
}
