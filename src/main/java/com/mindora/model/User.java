package com.mindora.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor; // sert à générer un constructeur avec tous les arguments
import lombok.Data; // sert à générer les getters et setters
import lombok.NoArgsConstructor; // sert à générer un constructeur sans arguments
import java.time.LocalDateTime; // pour la date et l'heure

@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // Long signifie que l'id est un nombre entier long

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable=false)
    private String activity;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

}