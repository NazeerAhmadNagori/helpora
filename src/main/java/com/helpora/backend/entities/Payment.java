package com.helpora.backend.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
public class Payment extends BaseEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "payment_id")
	private Long paymentId;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "booking_id", nullable = false)
	private Booking booking;
	@Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal amount;
	@Enumerated(EnumType.STRING)
	@Column(name = "payment_method", nullable = false, length = 30)
	private PaymentMethod paymentMethod;
	@Enumerated(EnumType.STRING)
	@Column(name = "payment_status", nullable = false, length = 20)
	private PaymentStatus paymentStatus;
	@Column(name = "payment_date")
	private LocalDateTime paymentDate;
	@Column(name = "transaction_id", length = 150)
	private String transactionId;
	@Column(name = "razorpay_order_id", length = 150)
	private String razorpayOrderId;
	@Column(name = "is_active")
	private Boolean isActive = true;
}
