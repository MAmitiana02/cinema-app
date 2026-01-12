package com.example.cinema.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "seances")
public class Seance {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne @JoinColumn(name="film_id")
	private Film film;
	@ManyToOne @JoinColumn(name="salle_id")
	private Salle salle;
	@Column(name="date_heure_debut")
	private LocalDateTime dateHeureDebut;
	@Column(name="prix_centimes")
	private Integer prixCentimes;
	// getters/setters
	public Long getId(){return id;}
	public void setId(Long id){this.id=id;}
	public Film getFilm(){return film;}
	public void setFilm(Film f){this.film=f;}
	public Salle getSalle(){return salle;}
	public void setSalle(Salle s){this.salle=s;}
	public LocalDateTime getDateHeureDebut(){return dateHeureDebut;}
	public void setDateHeureDebut(LocalDateTime d){this.dateHeureDebut=d;}
	public Integer getPrixCentimes(){return prixCentimes;}
	public void setPrixCentimes(Integer p){this.prixCentimes=p;}
}
