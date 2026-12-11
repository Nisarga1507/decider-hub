package com.deciderhub.repository;

import com.deciderhub.model.Interaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InteractionRepository extends JpaRepository<Interaction, Long> {
    List<Interaction> findByContentItemIdOrderByCreatedAtDesc(Long contentId);
    List<Interaction> findAllByOrderByCreatedAtDesc();
    long countByContentItemId(Long contentId);
}