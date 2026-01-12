package com.example.cinema.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cinemas")
public class Cinema {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name="nom")
	private String nom;
	@Column(name="adresse")
	private String adresse;
	// getters/setters
	public Long getId(){return id;}
	public void setId(Long id){this.id=id;}
	public String getNom(){return nom;}
	public void setNom(String n){this.nom=n;}
	public String getAdresse(){return adresse;}
	public void setAdresse(String a){this.adresse=a;}
}
