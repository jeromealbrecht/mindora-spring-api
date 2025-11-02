package com.mindora.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mindora.model.MindMap;

@Repository
public interface MindMapRepository extends JpaRepository<MindMap, Long> {

    List<MindMap> findByUserId(Long userId);

    boolean existsByIdAndUserId(Long id, Long userId);
}
