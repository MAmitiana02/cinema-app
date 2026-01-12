package com.example.cinema.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "genres")
public class Genre {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "nom")
	private String nom;
	// getters/setters
	public Long getId(){return id;}
	public void setId(Long id){this.id=id;}
	public String getNom(){return nom;}
	public void setNom(String n){this.nom=n;}
}
