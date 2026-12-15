package com.helpora.backend.entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "service_providers")
@Getter
@Setter
@NoArgsConstructor
public class ProviderProfile extends BaseEntity {
    @Id
    @Column(name = "provider_id")
    private Long providerId;
    @MapsId
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "provider_id")
    private User user;
    @Column(name = "business_name", nullable = false, length = 150)
    private String businessName;
    @Column(length = 500)
    private String description;
    @Column(length = 255)
    private String address;
    @Column(length = 100)
    private String city;
    @Column(length = 100)
    private String state;
    @Column(length = 10)
    private String pincode;
    @Column(name = "experience_years")
    private Integer experienceYears;
    @Column(name = "is_active")
    private Boolean isActive = true;
    @OneToMany(mappedBy = "provider")
    private List<ProviderService> providerServices = new ArrayList<>();
}
