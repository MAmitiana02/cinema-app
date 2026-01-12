package com.example.cinema.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "films")
public class Film {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name="titre")
	private String titre;
	@Column(name="description", columnDefinition = "text")
	private String description;
	@Column(name="duree_minutes")
	private Integer dureeMinutes;
	@Column(name="date_sortie")
	private LocalDate dateSortie;
	@Column(name="url_affiche")
	private String urlAffiche;
	@Column(name="note_moyenne")
	private Double noteMoyenne;
	@Column(name="cree_le")
	private LocalDateTime creeLe;

	@ManyToMany
	@JoinTable(name="film_genre",
		joinColumns = @JoinColumn(name="film_id"),
		inverseJoinColumns = @JoinColumn(name="genre_id"))
	private Set<Genre> genres;

	// getters/setters
	public Long getId(){return id;}
	public void setId(Long id){this.id=id;}
	public String getTitre(){return titre;}
	public void setTitre(String t){this.titre=t;}
	public String getDescription(){return description;}
	public void setDescription(String d){this.description=d;}
	public Integer getDureeMinutes(){return dureeMinutes;}
	public void setDureeMinutes(Integer d){this.dureeMinutes=d;}
	public LocalDate getDateSortie(){return dateSortie;}
	public void setDateSortie(LocalDate d){this.dateSortie=d;}
	public String getUrlAffiche(){return urlAffiche;}
	public void setUrlAffiche(String u){this.urlAffiche=u;}
	public Double getNoteMoyenne(){return noteMoyenne;}
	public void setNoteMoyenne(Double n){this.noteMoyenne=n;}
	public Set<Genre> getGenres(){return genres;}
	public void setGenres(Set<Genre> g){this.genres=g;}
}
