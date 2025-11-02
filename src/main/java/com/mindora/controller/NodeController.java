package com.mindora.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mindora.model.Node;
import com.mindora.service.NodeService;

@RestController
@RequestMapping("/api/nodes")
@CrossOrigin(origins = "*")
public class NodeController {

    @Autowired
    private NodeService nodeService;

    // ==================== CREATE ====================
    // POST /api/nodes
    @PostMapping
    public ResponseEntity<Node> createNode(@RequestBody Node node) {
        try {
            Node createdNode = nodeService.createNode(node);
            return new ResponseEntity<>(createdNode, HttpStatus.CREATED); // 201
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST); // 400
        }
    }

    // ==================== READ ====================
    // GET /api/nodes/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Node> getNodeById(@PathVariable Long id) {
        try {
            Node node = nodeService.getNodeById(id);
            return new ResponseEntity<>(node, HttpStatus.OK); // 200
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
        }
    }

    // GET /api/nodes/mindmap/{mindMapId}
    @GetMapping("/mindmap/{mindMapId}")
    public ResponseEntity<List<Node>> getNodesByMindMapId(@PathVariable Long mindMapId) {
        List<Node> nodes = nodeService.getNodesByMindMapId(mindMapId);
        return new ResponseEntity<>(nodes, HttpStatus.OK); // 200
    }

    // GET /api/nodes/parent/{parentId}
    @GetMapping("/parent/{parentId}")
    public ResponseEntity<List<Node>> getNodesByParentId(@PathVariable Long parentId) {
        List<Node> nodes = nodeService.getNodesByParentId(parentId);
        return new ResponseEntity<>(nodes, HttpStatus.OK); // 200
    }

    // ==================== UPDATE ====================
    // PUT /api/nodes/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Node> updateNode(@PathVariable Long id, @RequestBody Node nodeDetails) {
        try {
            Node updatedNode = nodeService.updateNode(id, nodeDetails);
            return new ResponseEntity<>(updatedNode, HttpStatus.OK); // 200
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND); // 404
        }
    }

    // ==================== DELETE ====================
    // DELETE /api/nodes/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNode(@PathVariable Long id) {
        try {
            nodeService.deleteNode(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
        }
    }
}
