package com.mindora.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mindora.model.Node;

@Repository
public interface NodeRepository extends JpaRepository<Node, Long> {

    List<Node> findByMindMapId(Long mindMapId);

    List<Node> findByParentId(Long parentId);

    List<Node> findByMindMapIdAndParentIdIsNull(Long mindMapId);
}
