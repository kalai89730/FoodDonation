package com.zerowasteconnect.fooddonation.repository;

import com.zerowasteconnect.fooddonation.model.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DonorRepository extends JpaRepository<Donor, Long> {
    // ✅ Correct way to query by userId inside Users
    Optional<Donor> findByUser_Id(Long userId);
}
