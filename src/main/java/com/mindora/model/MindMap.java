package com.mindora.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor; // sert à générer un constructeur avec tous les arguments
import lombok.Data; // sert à générer les getters et setters
import lombok.NoArgsConstructor; // sert à générer un constructeur sans arguments
import java.time.LocalDateTime; // pour la date et l'heure

@Entity
@Table(name="mindmaps")
@Data
@AllArgsConstructor
@NoArgsConstructor

// convention de nommage pour la table : le PascalCase de la classe

public class MindMap {
    @Id
    // strategy = GenerationType.IDENTITY signifie que l'id est auto-généré par la base de données
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private Long userId; // Foreign Key vers User

    private Long rootNodeId; // Foreign Key vers Node (peut être null au début)

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    // méthode pour créer la date de création
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    // méthode pour créer la date de mise à jour
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}