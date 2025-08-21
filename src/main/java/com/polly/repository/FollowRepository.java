package com.polly.repository;

import com.polly.model.Follow;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FollowRepository extends JpaRepository<Follow, Long> {
    boolean existsByPollIdAndUserId(Long pollId, Long userId);
}
