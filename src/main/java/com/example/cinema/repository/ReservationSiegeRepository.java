package com.example.cinema.repository;
import com.example.cinema.entity.ReservationSiege;
import com.example.cinema.entity.ReservationSiegeId;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ReservationSiegeRepository extends JpaRepository<ReservationSiege, ReservationSiegeId> {}
