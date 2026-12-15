package com.helpora.backend.entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "consumers")
@Getter
@Setter
@NoArgsConstructor
public class ConsumerProfile extends BaseEntity {
	@Id
	@Column(name = "consumer_id")
	private Long consumerId;
	@MapsId
	@OneToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "consumer_id")
	private User user;
	@Column(length = 255)
	private String address;
	@Column(length = 100)
	private String city;
	@Column(length = 100)
	private String state;
	@Column(length = 10)
	private String pincode;
	@Column(name = "is_active")
	private Boolean isActive = true;
	@OneToMany(mappedBy = "consumer")
	private List<Booking> bookings = new ArrayList<>();
}
