package com.zerowasteconnect.fooddonation.service;

import com.zerowasteconnect.fooddonation.exception.DonorNotFoundException;
import com.zerowasteconnect.fooddonation.exception.UserNotFoundException;
import com.zerowasteconnect.fooddonation.model.Donor;
import com.zerowasteconnect.fooddonation.model.Users;
import com.zerowasteconnect.fooddonation.repository.DonorRepository;
import com.zerowasteconnect.fooddonation.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DonorService {

    @Autowired
    private DonorRepository donorRepository;

    @Autowired
    private UserRepository userRepository;

    // Create donor profile for a registered user
    public Donor saveDonor(Long userId, String address, String phone) {
        Users user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        Donor donor = new Donor();
        donor.setUser(user);
        donor.setAddress(address);
        donor.setPhone(phone);
        donor.setTotalDonations(0);

        return donorRepository.save(donor);
    }

    // Get donor profile by linked userId
    public Donor getDonorByUserId(Long userId) {
        return donorRepository.findByUser_Id(userId)
                .orElseThrow(() -> new DonorNotFoundException(userId));
    }

    // Update donor details by donorId (partial update supported)
    @Transactional
    public Donor updateDonor(Long donorId, String address, String phone) {
        Donor donor = donorRepository.findById(donorId)
                .orElseThrow(() -> new DonorNotFoundException(donorId));

        if (address != null && !address.isEmpty()) donor.setAddress(address);
        if (phone != null && !phone.isEmpty()) donor.setPhone(phone);

        return donorRepository.save(donor);
    }

    // Update donor details by userId (partial update)
    @Transactional
    public Donor updateDonorByUserId(Long userId, String address, String phone) {
        Donor donor = donorRepository.findByUser_Id(userId)
                .orElseThrow(() -> new DonorNotFoundException(userId));

        if (address != null && !address.isEmpty()) donor.setAddress(address);
        if (phone != null && !phone.isEmpty()) donor.setPhone(phone);

        return donorRepository.save(donor);
    }

    // Increment total donations safely
    @Transactional
    public void incrementDonations(Long donorId) {
        Donor donor = donorRepository.findById(donorId)
                .orElseThrow(() -> new DonorNotFoundException(donorId));

        donor.setTotalDonations(donor.getTotalDonations() + 1);
        donorRepository.save(donor);
    }
}
