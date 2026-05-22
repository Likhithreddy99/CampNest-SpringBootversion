package com.campnest.backend.repository;

import com.campnest.backend.model.Camp;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface CampRepository extends JpaRepository<Camp, UUID> {

	List<Camp> findByAuthorId(UUID authorId);

}
