package com.sk.domain;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Find user by email
     */
    Optional<User> findByEmail(String email);

    /**
     * Find all users by status
     */
    List<User> findByStatus(User.UserStatus status);

    /**
     * Check if email exists
     */
    boolean existsByEmail(String email);

    /**
     * Find users by name containing (case-insensitive)
     */
    List<User> findByNameContainingIgnoreCase(String name);

    /**
     * Custom query example: Find active users created after a specific date
     */
    @Query("SELECT u FROM User u WHERE u.status = :status AND u.createdAt >= :fromDate")
    List<User> findActiveUsersCreatedAfter(
            @Param("status") User.UserStatus status,
            @Param("fromDate") java.time.LocalDateTime fromDate
    );
}
