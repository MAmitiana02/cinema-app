package com.example.cinema.service;

import com.example.cinema.entity.Utilisateur;
import com.example.cinema.repository.UtilisateurRepository;
import com.example.cinema.repository.RoleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
public class UserService implements UserDetailsService {
	private final UtilisateurRepository utilisateurRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEncoder;
	private final Logger logger = LoggerFactory.getLogger(UserService.class);

	public UserService(UtilisateurRepository uRepo, RoleRepository rRepo, PasswordEncoder encoder){
		this.utilisateurRepository = uRepo;
		this.roleRepository = rRepo;
		this.passwordEncoder = encoder;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Utilisateur u = utilisateurRepository.findByNomUtilisateur(username)
			.orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé"));
		String roleName = u.getRole() != null ? u.getRole().getNom() : "USER";
		return User.withUsername(u.getNomUtilisateur())
			.password(u.getMotDePasse())
			.authorities(new SimpleGrantedAuthority("ROLE_" + roleName))
			.build();
	}

	@Transactional
	public Utilisateur register(Utilisateur u, String roleName){
		// Vérifier existence par nom_utilisateur ou email pour éviter duplicate key
		Optional<Utilisateur> byUsername = utilisateurRepository.findByNomUtilisateur(u.getNomUtilisateur());
		if (byUsername.isPresent()) {
			logger.info("Inscription ignorée : nom_utilisateur existe = {}", u.getNomUtilisateur());
			return byUsername.get();
		}
		Optional<Utilisateur> byEmail = utilisateurRepository.findByEmail(u.getEmail());
		if (byEmail.isPresent()) {
			logger.info("Inscription ignorée : email existe = {}", u.getEmail());
			return byEmail.get();
		}

		u.setMotDePasse(passwordEncoder.encode(u.getMotDePasse()));
		roleRepository.findByNom(roleName).ifPresent(u::setRole);
		Utilisateur saved = utilisateurRepository.saveAndFlush(u);
		logger.info("Nouvel utilisateur créé id={} nom_utilisateur={}", saved.getId(), saved.getNomUtilisateur());
		return saved;
	}
}
