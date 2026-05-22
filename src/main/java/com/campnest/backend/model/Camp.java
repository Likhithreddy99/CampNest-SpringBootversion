package com.campnest.backend.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.util.UUID;
import java.util.List;

@Entity
@Table(name = "camps")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Camp {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(updatable = false, nullable = false)
	private UUID id;

	@Column(nullable = false)
	private String title;

	@Column(nullable = false)
	private String location;

	@Column(nullable = false, columnDefinition = "TEXT")
	private String description;

	@Column(name = "image_url")
	private String imageUrl;

	@JdbcTypeCode(SqlTypes.ARRAY)
	@Column(columnDefinition = "varchar[]")
	private List<String> tags;

	@JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "nearby_stays", columnDefinition = "jsonb")
	private String nearbyStays;

	@Column(name = "average_rating")
	private Float averageRating;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "author_id", nullable = false)
	private User author;

	@OneToMany(mappedBy = "camp", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Review> reviews;

}
