package com.mindora.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity; // sert à générer un constructeur avec tous les arguments
import jakarta.persistence.GeneratedValue; // sert à générer les getters et setters
import jakarta.persistence.GenerationType; // sert à générer un constructeur sans arguments
import jakarta.persistence.Id; // pour la date et l'heure
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "nodes")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Node {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private Long mindMapId; // Foreign Key vers MindMap

    private Long parentId;

    @Column(nullable = false)
    private Double x;

    @Column(nullable = false)
    private Double y;

    private String color;

    private Integer size;

    private String style;
}
