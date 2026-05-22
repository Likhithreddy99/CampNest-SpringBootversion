package com.campnest.backend.repository;

import com.campnest.backend.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface ReviewRepository extends JpaRepository<Review, UUID> {

	List<Review> findByCampId(UUID campId);

	List<Review> findByAuthorId(UUID authorId);

}
