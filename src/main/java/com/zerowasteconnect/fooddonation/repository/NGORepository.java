package com.zerowasteconnect.fooddonation.repository;


import com.zerowasteconnect.fooddonation.model.NGO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NGORepository extends JpaRepository<NGO, Long> {
    NGO findByUser_Id(Long id);  // ✅ matches Users.id
}
