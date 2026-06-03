package com.ozen.eventplatform.userservice.user.repository;

import com.ozen.eventplatform.userservice.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User,Integer> {

    List<User> findAll();

    Optional<User> findUserById(UUID id);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
