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

import com.mindora.model.MindMap;
import com.mindora.service.MindMapService;

@RestController
@RequestMapping("/api/mindmaps")
@CrossOrigin(origins = "*")
public class MindMapController {

    @Autowired
    private MindMapService mindMapService;

    // ==================== CREATE ====================
    // POST /api/mindmaps
    @PostMapping
    public ResponseEntity<MindMap> createMindMap(@RequestBody MindMap mindMap) {
        try {
            MindMap createdMindMap = mindMapService.createMindMap(mindMap);
            return new ResponseEntity<>(createdMindMap, HttpStatus.CREATED); // 201
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST); // 400
        }
    }

    // ==================== READ ====================
    // GET /api/mindmaps/{id}
    @GetMapping("/{id}")
    public ResponseEntity<MindMap> getMindMapById(@PathVariable Long id) {
        try {
            MindMap mindMap = mindMapService.getMindMapById(id);
            return new ResponseEntity<>(mindMap, HttpStatus.OK); // 200
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
        }
    }

    // GET /api/mindmaps/user/{userId}
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<MindMap>> getMindMapsByUserId(@PathVariable Long userId) {
        List<MindMap> mindMaps = mindMapService.getMindMapsByUserId(userId);
        return new ResponseEntity<>(mindMaps, HttpStatus.OK); // 200
    }

    // ==================== UPDATE ====================
    // PUT /api/mindmaps/{id}
    @PutMapping("/{id}")
    public ResponseEntity<MindMap> updateMindMap(@PathVariable Long id, @RequestBody MindMap mindMapDetails) {
        try {
            MindMap updatedMindMap = mindMapService.updateMindMap(id, mindMapDetails);
            return new ResponseEntity<>(updatedMindMap, HttpStatus.OK); // 200
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND); // 404
        }
    }

    // ==================== DELETE ====================
    // DELETE /api/mindmaps/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMindMap(@PathVariable Long id) {
        try {
            mindMapService.deleteMindMap(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
        }
    }
}
