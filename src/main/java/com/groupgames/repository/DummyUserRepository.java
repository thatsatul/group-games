package com.groupgames.repository;

import com.groupgames.model.DummyUser;
import com.groupgames.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DummyUserRepository extends JpaRepository<DummyUser, Long> {
    List<DummyUser> findByUser(User user);
}
