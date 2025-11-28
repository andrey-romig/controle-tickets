package com.andrey.tcc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.andrey.tcc.entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
