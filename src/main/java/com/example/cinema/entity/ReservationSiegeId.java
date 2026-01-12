package com.example.cinema.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ReservationSiegeId implements Serializable {
	private static final long serialVersionUID = 1L;

	@Column(name="reservation_id")
	private Long reservationId;
	@Column(name="siege_id")
	private Long siegeId;

	public ReservationSiegeId(){}

	public ReservationSiegeId(Long r, Long s){this.reservationId=r; this.siegeId=s;}

	// getters/setters, equals/hashCode
	public Long getReservationId(){return reservationId;}
	public void setReservationId(Long r){this.reservationId=r;}
	public Long getSiegeId(){return siegeId;}
	public void setSiegeId(Long s){this.siegeId=s;}
	@Override public boolean equals(Object o){ if(this==o) return true; if(!(o instanceof ReservationSiegeId)) return false; ReservationSiegeId r=(ReservationSiegeId)o; return Objects.equals(reservationId,r.reservationId)&&Objects.equals(siegeId,r.siegeId); }
	@Override public int hashCode(){ return Objects.hash(reservationId,siegeId); }
}
