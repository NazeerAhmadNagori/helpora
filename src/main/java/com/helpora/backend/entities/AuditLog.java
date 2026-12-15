package com.helpora.backend.entities;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "audit_logs")
@Getter
@Setter
@NoArgsConstructor
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id")
    private Long logId;
    @Column(nullable = false, length = 100)
    private String action;
    @Column(length = 1000)
    private String details;
    @Column(name = "ip_address", length = 45)
    private String ipAddress;
    @Column(nullable = false)
    private LocalDateTime timestamp;
    @Column(name = "user_email", length = 100)
    private String userEmail;
    @Column(name = "user_role", length = 20)
    private String userRole;
}
