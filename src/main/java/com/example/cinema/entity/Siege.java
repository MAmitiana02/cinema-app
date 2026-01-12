package com.example.cinema.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "sieges")
public class Siege {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne @JoinColumn(name="salle_id")
	private Salle salle;
	@Column(name="rang")
	private String rang;
	@Column(name="numero_siege")
	private Integer numeroSiege;
	// getters/setters
	public Long getId(){return id;}
	public void setId(Long id){this.id=id;}
	public Salle getSalle(){return salle;}
	public void setSalle(Salle s){this.salle=s;}
	public String getRang(){return rang;}
	public void setRang(String r){this.rang=r;}
	public Integer getNumeroSiege(){return numeroSiege;}
	public void setNumeroSiege(Integer n){this.numeroSiege=n;}
}
