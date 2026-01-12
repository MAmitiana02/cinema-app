package com.example.cinema.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "avis")
public class Avis {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne @JoinColumn(name="utilisateur_id")
	private Utilisateur utilisateur;
	@ManyToOne @JoinColumn(name="film_id")
	private Film film;
	@Column(name="note")
	private Integer note;
	@Column(name="commentaire", columnDefinition = "text")
	private String commentaire;
	@Column(name="cree_le")
	private LocalDateTime creeLe;
	// getters/setters
	public Long getId(){return id;}
	public void setId(Long id){this.id=id;}
	public Utilisateur getUtilisateur(){return utilisateur;}
	public void setUtilisateur(Utilisateur u){this.utilisateur=u;}
	public Film getFilm(){return film;}
	public void setFilm(Film f){this.film=f;}
	public Integer getNote(){return note;}
	public void setNote(Integer n){this.note=n;}
	public String getCommentaire(){return commentaire;}
	public void setCommentaire(String c){this.commentaire=c;}
	public LocalDateTime getCreeLe(){return creeLe;}
	public void setCreeLe(LocalDateTime t){this.creeLe=t;}
}
