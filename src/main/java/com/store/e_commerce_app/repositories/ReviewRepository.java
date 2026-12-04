package com.store.e_commerce_app.repositories;

import com.store.e_commerce_app.entities.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByProductProductIdAndIsPublishedTrue(Long productId);
    Page<Review> findAllByIsPublishedTrue(Pageable pageable);
    List<Review> findByProductProductId(Long productId);
    Page<Review> findByProductOwnerUserIdOrderByCreatedAtDesc(Long ownerId, Pageable pageable);
    List<Review> findByProductOwnerUserIdAndIsPublishedTrueOrderByCreatedAtDesc(Long ownerId);
    List<Review> findByProductProductIdAndProductOwnerUserIdAndIsPublishedTrue(Long productId, Long ownerId);
    Page<Review> findAll(Pageable pageable);
}

