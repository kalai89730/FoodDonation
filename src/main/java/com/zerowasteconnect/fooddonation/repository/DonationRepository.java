package com.zerowasteconnect.fooddonation.repository;

import com.zerowasteconnect.fooddonation.model.Donation;
import com.zerowasteconnect.fooddonation.model.Donor;
import com.zerowasteconnect.fooddonation.model.FoodStatus;
import com.zerowasteconnect.fooddonation.model.NGO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DonationRepository extends JpaRepository<Donation, Long> {
    List<Donation> findByDonorDonorId(Long donorId);
    List<Donation> findByNgoNgoId(Long ngoId);
    List<Donation> findByDonor(Donor donor);
    List<Donation> findByNgo(NGO ngo);

    List<Donation> findByStatus(FoodStatus foodStatus);
    @Query("SELECT d FROM Donation d WHERE d.status = 'AVAILABLE'")
    List<Donation> getAvailableDonations();
}