package com.zerowasteconnect.fooddonation.service;


import com.zerowasteconnect.fooddonation.model.*;
import com.zerowasteconnect.fooddonation.repository.NGORepository;
import com.zerowasteconnect.fooddonation.repository.DonationRepository;
import com.zerowasteconnect.fooddonation.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NGOService {

    @Autowired
    private NGORepository ngoRepository;

    @Autowired
    private DonationRepository donationRepository;

    @Autowired
    private UserRepository userRepository;

    public NGO registerNGO(NGO ngo) {
        ngo.setVerified(false); // Needs admin approval
        return ngoRepository.save(ngo);
    }

    public NGO registerNGO(Long userId) {
        Users user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        NGO ngo = NGO.builder()
                .user(user)
                .verified(false)
                .build();

        return ngoRepository.save(ngo);
    }

    public List<Donation> viewAvailableDonations() {
        return donationRepository.findByStatus(FoodStatus.AVAILABLE);
    }

    public Donation claimDonation(Long ngoId, Long donationId) {
        NGO ngo = ngoRepository.findById(ngoId)
                .orElseThrow(() -> new RuntimeException("NGO not found"));

        Donation donation = donationRepository.findById(donationId)
                .orElseThrow(() -> new RuntimeException("Donation not found"));

        if (donation.getStatus() != FoodStatus.AVAILABLE) {
            throw new RuntimeException("Donation is not available");
        }

        donation.setNgo(ngo);
        donation.setStatus(FoodStatus.CLAIMED);

        return donationRepository.save(donation);
    }

    public NGO getNGOByUserId(Long userId) {
        return ngoRepository.findByUser_Id(userId); // ✅ fixed
    }
}
