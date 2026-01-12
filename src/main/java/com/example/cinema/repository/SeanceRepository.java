package com.example.cinema.repository;
import com.example.cinema.entity.Seance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface SeanceRepository extends JpaRepository<Seance, Long> {
	List<Seance> findByFilmId(Long filmId);
}
