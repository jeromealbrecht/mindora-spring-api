package com.mindora.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mindora.model.Node;
import com.mindora.repository.NodeRepository;

@Service
public class NodeService {

    @Autowired
    private NodeRepository nodeRepository;

    public Node createNode(Node node) {
        return nodeRepository.save(node);
    }

    public Node getNodeById(Long id) {
        return nodeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Node not found"));
    }

    public Node updateNode(Long id, Node nodeDetails) {
        Node node = getNodeById(id);
        node.setContent(nodeDetails.getContent());
        node.setParentId(nodeDetails.getParentId());
        node.setX(nodeDetails.getX());
        node.setY(nodeDetails.getY());
        node.setColor(nodeDetails.getColor());
        node.setSize(nodeDetails.getSize());
        node.setStyle(nodeDetails.getStyle());
        return nodeRepository.save(node);
    }

    public void deleteNode(Long id) {
        nodeRepository.deleteById(id);
    }

    public List<Node> getNodesByMindMapId(Long mindMapId) {
        return nodeRepository.findByMindMapId(mindMapId);
    }

    public List<Node> getNodesByParentId(Long parentId) {
        return nodeRepository.findByParentId(parentId);
    }
}
