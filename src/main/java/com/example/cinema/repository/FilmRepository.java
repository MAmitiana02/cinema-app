package com.example.cinema.repository;
import com.example.cinema.entity.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
public interface FilmRepository extends JpaRepository<Film, Long> {
	@Query("SELECT f FROM Film f WHERE lower(f.titre) LIKE lower(concat('%',?1,'%'))")
	List<Film> searchByTitre(String q);
}
