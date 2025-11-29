package com.nikhil.project.hospitalManagement.repository;

import com.nikhil.project.hospitalManagement.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    @Query(value = "select * from APP_USER", nativeQuery = true)
    Page<User> findAllUsers(Pageable pageable);
}
