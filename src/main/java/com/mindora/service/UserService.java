package com.mindora.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired; // sert à injecter les dépendances
import org.springframework.stereotype.Service; // sert à indiquer que la classe est un service

import com.mindora.model.User;
import com.mindora.repository.UserRepository;

@Service
public class UserService {

    // Injection du Repository
    @Autowired
    private UserRepository userRepository;

    // Méthodes pour la gestion des utilisateurs CRUD
    // Créer un nouvel utilisateur
    public User createUser(User user) {
        // Vérifier si l'utilisateur existe déjà
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("L'email existe déjà");
        }
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Le nom d'utilisateur existe déjà");
        }
        // Créer l'utilisateur
        return userRepository.save(user);
    }

    // Récupérer un utilisateur par son id
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);

    }

    // Récupérer un user par son username
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // Récupérer tous les utilisateurs
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Mettre à jour un user
    public User updateUser(Long id, User userDetails) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setUsername(userDetails.getUsername());
        user.setEmail(userDetails.getEmail());
        user.setActivity(userDetails.getActivity());

        return userRepository.save(user);
    }

    // Supprimer un user
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found");
        }
        userRepository.deleteById(id);
    }
}
