package com.example.cinema.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "reservations")
public class Reservation {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne @JoinColumn(name="utilisateur_id")
	private Utilisateur utilisateur;
	@ManyToOne @JoinColumn(name="seance_id")
	private Seance seance;
	@Column(name="total_centimes")
	private Integer totalCentimes;
	@Column(name="statut")
	private String statut;
	@Column(name="reserve_le")
	private LocalDateTime reserveLe;
	@OneToMany(mappedBy = "reservation", cascade = CascadeType.ALL)
	private Set<ReservationSiege> reservationSieges;
	// getters/setters
	public Long getId(){return id;}
	public void setId(Long id){this.id=id;}
	public Utilisateur getUtilisateur(){return utilisateur;}
	public void setUtilisateur(Utilisateur u){this.utilisateur=u;}
	public Seance getSeance(){return seance;}
	public void setSeance(Seance s){this.seance=s;}
	public Integer getTotalCentimes(){return totalCentimes;}
	public void setTotalCentimes(Integer t){this.totalCentimes=t;}
	public String getStatut(){return statut;}
	public void setStatut(String s){this.statut=s;}
	public LocalDateTime getReserveLe(){return reserveLe;}
	public void setReserveLe(LocalDateTime t){this.reserveLe=t;}
	public Set<ReservationSiege> getReservationSieges(){return reservationSieges;}
	public void setReservationSieges(Set<ReservationSiege> r){this.reservationSieges=r;}
}
