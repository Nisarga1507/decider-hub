package com.deciderhub.repository;

import com.deciderhub.model.ContentItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContentRepository extends JpaRepository<ContentItem, Long> {
    List<ContentItem> findByTypeOrderByCreatedAtDesc(String type);
    List<ContentItem> findAllByOrderByCreatedAtDesc();
}