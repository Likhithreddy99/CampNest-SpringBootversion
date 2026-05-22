package com.campnest.backend.controller;

import com.campnest.backend.dto.JwtResponse;
import com.campnest.backend.dto.LoginRequest;
import com.campnest.backend.dto.SignupRequest;
import com.campnest.backend.model.Role;
import com.campnest.backend.model.User;
import com.campnest.backend.repository.UserRepository;
import com.campnest.backend.security.JwtUtils;
import com.campnest.backend.security.UserDetailsImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	AuthenticationManager authenticationManager;

	@Autowired
	UserRepository userRepository;

	@Autowired
	PasswordEncoder encoder;

	@Autowired
	JwtUtils jwtUtils;

	@PostMapping("/login")
	public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
		Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

		SecurityContextHolder.getContext().setAuthentication(authentication);
		String jwt = jwtUtils.generateJwtToken(authentication);

		UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
		List<String> roles = userDetails.getAuthorities()
			.stream()
			.map(item -> item.getAuthority())
			.collect(Collectors.toList());

		return ResponseEntity
			.ok(new JwtResponse(jwt, userDetails.getId(), userDetails.getUsername(), userDetails.getEmail(), roles));
	}

	@PostMapping("/register")
	public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequest signUpRequest) {
		if (userRepository.findByUsername(signUpRequest.getUsername()).isPresent()) {
			return ResponseEntity.badRequest().body("Error: Username is already taken!");
		}

		if (userRepository.findByEmail(signUpRequest.getEmail()).isPresent()) {
			return ResponseEntity.badRequest().body("Error: Email is already in use!");
		}

		User user = User.builder()
			.username(signUpRequest.getUsername())
			.email(signUpRequest.getEmail())
			.password(encoder.encode(signUpRequest.getPassword()))
			.role(Role.user)
			.build();

		userRepository.save(user);

		return ResponseEntity.ok("User registered successfully!");
	}

}
