package org.example.payment.repository;

import jakarta.persistence.LockModeType;
import org.example.payment.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> getUserById(Long Id);
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("Select u from User u where u.Id=:Id")
    Optional<User> getByIdForUpdate(@Param("id") Long Id);
}
