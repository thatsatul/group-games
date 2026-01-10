package com.groupgames.repository;

import com.groupgames.model.UserAuth;
import com.groupgames.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserAuthRepository extends JpaRepository<UserAuth, Long> {
    Optional<UserAuth> findByToken(String token);
    Optional<UserAuth> findTopByUserOrderByCreatedAtDesc(User user);
}
