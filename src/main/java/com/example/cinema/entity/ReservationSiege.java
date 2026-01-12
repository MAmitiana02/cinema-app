package com.example.cinema.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reservation_sieges")
public class ReservationSiege {
	@EmbeddedId
	private ReservationSiegeId id;

	@ManyToOne
	@MapsId("reservationId")
	@JoinColumn(name="reservation_id")
	private Reservation reservation;

	@ManyToOne
	@MapsId("siegeId")
	@JoinColumn(name="siege_id")
	private Siege siege;

	// getters/setters
	public ReservationSiegeId getId(){return id;}
	public void setId(ReservationSiegeId id){this.id=id;}
	public Reservation getReservation(){return reservation;}
	public void setReservation(Reservation r){this.reservation=r;}
	public Siege getSiege(){return siege;}
	public void setSiege(Siege s){this.siege=s;}
}
