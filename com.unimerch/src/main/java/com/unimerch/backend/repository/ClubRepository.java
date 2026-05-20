package com.unimerch.backend.repository;

import com.unimerch.backend.model.Club;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClubRepository extends JpaRepository<Club, Long> {
    Optional<Club> findByAdminEmail(String adminEmail);
}