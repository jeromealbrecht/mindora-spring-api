package com.mindora.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mindora.model.MindMap;
import com.mindora.model.Node;
import com.mindora.model.User;
import com.mindora.repository.MindMapRepository;
import com.mindora.repository.NodeRepository;
import com.mindora.repository.UserRepository; // sert à indiquer que la classe est un service

@Service
public class MindMapService {

    @Autowired
    private MindMapRepository mindMapRepository;

    @Autowired
    private NodeRepository nodeRepository;

    @Autowired
    private UserRepository userRepository;

    public MindMap createMindMap(MindMap mindMap) {
        // 1. Vérifier que le user existe (avec userId)
        User user = userRepository.findById(mindMap.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (user == null) {
            throw new RuntimeException("User not found");
        }
        // 2. Sauvegarder la MindMap SANS rootNodeId d'abord
        MindMap savedMindMap = mindMapRepository.save(mindMap);
        // rootNodeId est null au début
        // 3. Créer le nœud racine

        Node newRootNode = new Node();
        newRootNode.setContent("Root Node");
        newRootNode.setMindMapId(savedMindMap.getId());
        newRootNode.setParentId(null);
        newRootNode.setX(0.0);
        newRootNode.setY(0.0);
        nodeRepository.save(newRootNode);
        // 4. Mettre à jour la MindMap avec le rootNodeId
        savedMindMap.setRootNodeId(newRootNode.getId());
        mindMapRepository.save(savedMindMap);
        return savedMindMap;
    }

    public MindMap getMindMapById(Long id) {
        return mindMapRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MindMap not found"));
    }

    public MindMap updateMindMap(Long id, MindMap mindMap) {
        MindMap existingMindMap = getMindMapById(id);
        existingMindMap.setTitle(mindMap.getTitle());
        existingMindMap.setDescription(mindMap.getDescription());
        return mindMapRepository.save(existingMindMap);
    }

    public void deleteMindMap(Long id) {
        // 1. Récupérer tous les nœuds de cette MindMap
        List<Node> nodes = nodeRepository.findByMindMapId(id);

        // 2. Supprimer tous les nœuds (sinon ils deviennent orphelins!)
        nodeRepository.deleteAll(nodes);

        // 3. Supprimer la MindMap
        mindMapRepository.deleteById(id);
    }

    // Récupérer toutes les MindMaps d'un utilisateur
    public List<MindMap> getMindMapsByUserId(Long userId) {
        return mindMapRepository.findByUserId(userId);
    }
}
