package com.mindora.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mindora.model.User; // sert à indiquer que la classe est un repository

// le repository sert à stocker les données dans la base de données
// JpaRepository est une interface qui contient les méthodes pour interagir avec la base de données
// User est la classe qui contient les données de l'utilisateur
// Long est le type de l'id de l'utilisateur
@Repository // sert à indiquer que la classe est un repository

// on manipule la table users
// User est la classe qui contient les données de l'utilisateur
// Long est le type de l'id de l'utilisateur
public interface UserRepository extends JpaRepository<User, Long> {

    // Traduction: "Ce Repository gère des objets de type User"
    Optional<User> findByUsername(String username);

    // Traduction: "Ce Repository gère des objets de type User"
    Optional<User> findByEmail(String email);
    // Traduction: "Ce Repository gère des objets de type User"

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);
}
