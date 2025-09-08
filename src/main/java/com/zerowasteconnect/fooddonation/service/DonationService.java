package com.zerowasteconnect.fooddonation.service;
import com.zerowasteconnect.fooddonation.model.*;
import com.zerowasteconnect.fooddonation.repository.DonationRepository;
import com.zerowasteconnect.fooddonation.repository.DonorRepository;
import com.zerowasteconnect.fooddonation.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonationService {

    @Autowired
    private DonationRepository donationRepository;

    public Donation createDonation(Donation donation) {
        return donationRepository.save(donation);
    }

    public List<Donation> getDonationsByDonor(Long donorId) {
        return donationRepository.findByDonorDonorId(donorId);
    }

    public List<Donation> getDonationsByNgo(Long ngoId) {
        return donationRepository.findByNgoNgoId(ngoId);
    }

    public Donation claimDonation(Long donationId, NGO ngo) {
        Donation donation = donationRepository.findById(donationId)
                .orElseThrow(() -> new RuntimeException("Donation not found"));
        donation.setNgo(ngo);
        donation.setStatus(FoodStatus.CLAIMED);
        return donationRepository.save(donation);
    }

    public List<Donation> getAvailableDonations() {
        return donationRepository.getAvailableDonations();
    }
}

