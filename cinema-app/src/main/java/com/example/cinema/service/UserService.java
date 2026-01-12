package com.example.cinema.service;

import com.example.cinema.entity.Utilisateur;
import com.example.cinema.repository.UtilisateurRepository;
import com.example.cinema.repository.RoleRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;

@Service
public class UserService implements UserDetailsService {
	private final UtilisateurRepository utilisateurRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEncoder;

	public UserService(UtilisateurRepository uRepo, RoleRepository rRepo, PasswordEncoder encoder){
		this.utilisateurRepository = uRepo; this.roleRepository = rRepo; this.passwordEncoder = encoder;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Utilisateur u = utilisateurRepository.findByNomUtilisateur(username)
			.orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé"));
		return User.withUsername(u.getNomUtilisateur())
			.password(u.getMotDePasse())
			.authorities(new SimpleGrantedAuthority("ROLE_" + u.getRole().getNom()))
			.build();
	}

	@Transactional
	public Utilisateur register(Utilisateur u, String roleName){
		u.setMotDePasse(passwordEncoder.encode(u.getMotDePasse()));
		roleRepository.findByNom(roleName).ifPresent(u::setRole);
		return utilisateurRepository.save(u);
	}
}
