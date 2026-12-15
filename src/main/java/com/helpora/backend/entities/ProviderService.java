package com.helpora.backend.entities;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "provider_services", uniqueConstraints = @UniqueConstraint(columnNames = {"provider_id", "service_id"}))
@Getter
@Setter
@NoArgsConstructor
public class ProviderService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "provider_service_id")
    private Long providerServiceId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "provider_id", nullable = false)
    private ProviderProfile provider;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "service_id", nullable = false)
    private ServiceCatalog service;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;
    @Column(length = 500)
    private String description;
    @OneToMany(mappedBy = "providerService")
    private List<Booking> bookings = new ArrayList<>();
}
