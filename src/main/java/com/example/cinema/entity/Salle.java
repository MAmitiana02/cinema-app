package com.example.cinema.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "salles")
public class Salle {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne @JoinColumn(name="cinema_id")
	private Cinema cinema;
	@Column(name="nom")
	private String nom;
	@Column(name="nombre_sieges")
	private Integer nombreSieges;
	// getters/setters
	public Long getId(){return id;}
	public void setId(Long id){this.id=id;}
	public Cinema getCinema(){return cinema;}
	public void setCinema(Cinema c){this.cinema=c;}
	public String getNom(){return nom;}
	public void setNom(String n){this.nom=n;}
	public Integer getNombreSieges(){return nombreSieges;}
	public void setNombreSieges(Integer n){this.nombreSieges=n;}
}
