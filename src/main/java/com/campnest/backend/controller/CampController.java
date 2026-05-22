package com.campnest.backend.controller;

import com.campnest.backend.model.Camp;
import com.campnest.backend.model.User;
import com.campnest.backend.repository.CampRepository;
import com.campnest.backend.repository.UserRepository;
import com.campnest.backend.security.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/camps")
public class CampController {

	@Autowired
	CampRepository campRepository;

	@Autowired
	UserRepository userRepository;

	@GetMapping
	public List<Camp> getAllCamps() {
		return campRepository.findAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Camp> getCampById(@PathVariable UUID id) {
		Optional<Camp> camp = campRepository.findById(id);
		return camp.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<?> createCamp(@RequestBody Camp campRequest, Authentication authentication) {
		if (authentication == null || !authentication.isAuthenticated()) {
			return ResponseEntity.status(401).body("Unauthorized");
		}

		UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
		User user = userRepository.findById(userDetails.getId()).orElse(null);
		if (user == null) {
			return ResponseEntity.badRequest().body("User not found");
		}

		campRequest.setAuthor(user);
		Camp savedCamp = campRepository.save(campRequest);
		return ResponseEntity.ok(savedCamp);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteCamp(@PathVariable UUID id, Authentication authentication) {
		Optional<Camp> campOpt = campRepository.findById(id);
		if (!campOpt.isPresent()) {
			return ResponseEntity.notFound().build();
		}

		UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
		if (!campOpt.get().getAuthor().getId().equals(userDetails.getId())) {
			return ResponseEntity.status(403).body("You can only delete your own camps");
		}

		campRepository.deleteById(id);
		return ResponseEntity.ok("Camp deleted successfully");
	}

}
