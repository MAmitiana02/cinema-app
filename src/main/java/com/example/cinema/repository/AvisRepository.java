package com.example.cinema.repository;
import com.example.cinema.entity.Avis;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AvisRepository extends JpaRepository<Avis, Long> {
	List<Avis> findByFilmId(Long filmId);
}
