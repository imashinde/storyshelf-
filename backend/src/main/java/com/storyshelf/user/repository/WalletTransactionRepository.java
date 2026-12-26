package com.storyshelf.user.repository;

import com.storyshelf.user.entity.WalletTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WalletTransactionRepository extends JpaRepository<WalletTransaction, UUID> {

    List<WalletTransaction> findAllByUserIdOrderByCreatedAtDesc(UUID userId);
}
