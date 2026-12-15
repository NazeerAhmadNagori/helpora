package com.helpora.backend.entities;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bookings")
@Getter
@Setter
@NoArgsConstructor
public class Booking extends BaseEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "booking_id")
	private Long bookingId;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "consumer_id", nullable = false)
	private ConsumerProfile consumer;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "provider_service_id", nullable = false)
	private ProviderService providerService;
	@Column(name = "service_date", nullable = false)
	private LocalDate serviceDate;
	@Column(name = "service_time", nullable = false)
	private LocalTime serviceTime;
	@Column(name = "service_address", nullable = false, length = 255)
	private String serviceAddress;
	@Column(name = "special_instructions", length = 500)
	private String specialInstructions;
	@Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
	private BigDecimal totalAmount;
	@Enumerated(EnumType.STRING)
	@Column(name = "booking_status", nullable = false, length = 30)
	private BookingStatus bookingStatus;
	@Column(name = "is_active")
	private Boolean isActive = true;
// Diagram shows Booking 1 : N Payment
	@OneToMany(mappedBy = "booking")
	private List<Payment> payments = new ArrayList<>();
}
