package com.muyiwa.customerservice.repository;


import com.muyiwa.customerservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findById(Long id);

    /**
     * Checks if a user with the given email already exists.
     */
    boolean existsById(Long id);
}

