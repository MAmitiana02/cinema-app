package com.example.cinema.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "utilisateurs")
public class Utilisateur {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "nom_utilisateur", nullable = false, unique = true)
	private String nomUtilisateur;

	@Column(name = "email", nullable = false, unique = true)
	private String email;

	@Column(name = "mot_de_passe", nullable = false)
	private String motDePasse;

	@Column(name = "nom_complet")
	private String nomComplet;

	@ManyToOne
	@JoinColumn(name = "role_id")
	private Role role;

	@Column(name = "cree_le")
	private LocalDateTime creeLe;

	// getters/setters
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getNomUtilisateur() { return nomUtilisateur; }
	public void setNomUtilisateur(String n) { this.nomUtilisateur = n; }
	public String getEmail() { return email; }
	public void setEmail(String e) { this.email = e; }
	public String getMotDePasse() { return motDePasse; }
	public void setMotDePasse(String p) { this.motDePasse = p; }
	public String getNomComplet() { return nomComplet; }
	public void setNomComplet(String n) { this.nomComplet = n; }
	public Role getRole() { return role; }
	public void setRole(Role r) { this.role = r; }
	public LocalDateTime getCreeLe() { return creeLe; }
	public void setCreeLe(LocalDateTime t) { this.creeLe = t; }
}
