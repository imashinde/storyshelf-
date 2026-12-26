package com.storyshelf.catalog.repository;

import com.storyshelf.catalog.entity.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PublisherRepository extends JpaRepository<Publisher, UUID> {
    Optional<Publisher> findBySlugIgnoreCase(String slug);
}
