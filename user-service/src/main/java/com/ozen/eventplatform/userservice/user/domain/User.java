package com.ozen.eventplatform.userservice.user.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name="users",
        uniqueConstraints = {
        @UniqueConstraint(name="uk_users_email", columnNames = "email")
        },
        indexes = {
        @Index(name = "ix_users_email", columnList = "email")
        })
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User {
    @Id
    @GeneratedValue
    @JdbcTypeCode(SqlTypes.UUID) // PostgreSQL uuid type
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "full_name", nullable = false, length = 120)
    private String fullName;

    @Column(name = "email", nullable = false, length = 190)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 200)
    private String passwordHash;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Version
    @Column(name = "version", nullable = false)
    private long version;

    private User(String fullName, String email, String passwordHash) {
        this.fullName = requireNonBlank(fullName, "fullName");
        this.email = normalizeEmail(email);
        this.passwordHash = requireNonBlank(passwordHash, "passwordHash");
    }

    public static User create(String fullName, String email, String passwordHash) {
        return new User(fullName, email, passwordHash);
    }

    public void changeFullName(String newFullName) {
        this.fullName = requireNonBlank(newFullName, "fullName");
    }

    public void changePasswordHash(String newPasswordHash) {
        this.passwordHash = requireNonBlank(newPasswordHash, "passwordHash");
    }

    @PrePersist
    void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = Instant.now();
    }

    private static String normalizeEmail(String email) {
        String e = requireNonBlank(email, "email").trim().toLowerCase();
        if (e.length() > 190) throw new IllegalArgumentException("email is too long");
        return e;
    }

    private static String requireNonBlank(String v, String field) {
        if (v == null || v.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return v.trim();
    }
}
