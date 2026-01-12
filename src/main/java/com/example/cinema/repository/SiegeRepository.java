package com.example.cinema.repository;
import com.example.cinema.entity.Siege;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import jakarta.persistence.LockModeType;
import java.util.List;
public interface SiegeRepository extends JpaRepository<Siege, Long> {
	List<Siege> findBySalleId(Long salleId);

	// Méthode pour verrouiller des sièges (pessimistic lock)
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT s FROM Siege s WHERE s.id IN ?1")
	List<Siege> lockByIds(List<Long> ids);
}
