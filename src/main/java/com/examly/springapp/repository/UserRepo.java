package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.User;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

    @Query("SELECT u FROM User u WHERE u.role = ?1")
    List<User> findUsersByRole(String role);

    @Query("SELECT u FROM User u WHERE u.username = ?1 AND u.role = ?2")
    List<User> findUsersByUsernameAndRole(String username, String role);
}
