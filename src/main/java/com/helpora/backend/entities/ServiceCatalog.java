package com.helpora.backend.entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "services_catalog")
@Getter
@Setter
@NoArgsConstructor
public class ServiceCatalog extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "service_id")
    private Long serviceId;
    @Column(name = "service_name", nullable = false, unique = true, length = 100)
    private String serviceName;
    @Column(length = 500)
    private String description;
    @Column(name = "is_active")
    private Boolean isActive = true;
    @OneToMany(mappedBy = "service")
    private List<ProviderService> providerServices = new ArrayList<>();
}
