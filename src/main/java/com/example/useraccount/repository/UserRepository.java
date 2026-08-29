package com.example.useraccount.repository;

import com.example.useraccount.entity.Role;
import com.example.useraccount.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Find one user by email.
    // Optional means the user may or may not exist.
    Optional<User> findByEmail(String email);

    // Returns true if the email already exists in the database.
    // Useful during user registration.
    boolean existsByEmail(String email);

    // Count all users whose enabled field is true.
    long countByEnabledTrue();

    // Get all users whose enabled field is true.
    List<User> findByEnabledTrue();

    // Count users who have a role with the given role name.
    // Example: countByRoleName("ROLE_ADMIN")
    @Query("""
            SELECT COUNT(DISTINCT u)
            FROM User u
            JOIN u.roles r
            WHERE r.name = :roleName
            """)
    long countByRoleName(@Param("roleName") String roleName);

    // Find every user who has the given Role object.
    // Example: findByRoleContaining(adminRole)
    @Query("""
            SELECT u
            FROM User u
            JOIN u.roles r
            WHERE r = :role
            """)
    List<User> findByRoleContaining(@Param("role") Role role);
}