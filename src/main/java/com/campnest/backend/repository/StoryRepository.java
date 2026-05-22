package com.campnest.backend.repository;

import com.campnest.backend.model.Story;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface StoryRepository extends JpaRepository<Story, UUID> {

	List<Story> findByAuthorId(UUID authorId);

}
