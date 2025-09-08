package com.zerowasteconnect.fooddonation.service;

import com.zerowasteconnect.fooddonation.model.Donation;
import com.zerowasteconnect.fooddonation.model.Donor;
import com.zerowasteconnect.fooddonation.model.NGO;
import com.zerowasteconnect.fooddonation.repository.DonationRepository;
import com.zerowasteconnect.fooddonation.repository.DonorRepository;
import com.zerowasteconnect.fooddonation.repository.NGORepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class AdminService {

    @Autowired
    private DonationRepository donationRepository;

    @Autowired
    private DonorRepository donorRepository;

    @Autowired
    private NGORepository ngoRepository;

    // 🔹 View all donations
    public List<Donation> getAllDonations() {
        return donationRepository.findAll();
    }

    // 🔹 View all donors
    public List<Donor> getAllDonors() {
        return donorRepository.findAll();
    }

    // 🔹 View all NGOs
    public List<NGO> getAllNgos() {
        return ngoRepository.findAll();
    }

    // 🔹 View all donations by donor
    public List<Donation> getDonationsByDonor(Long donorId) {
        Donor donor = donorRepository.findById(donorId)
                .orElseThrow(() -> new RuntimeException("Donor not found"));
        return donationRepository.findByDonor(donor);
    }

    // 🔹 Get total quantity donated by donor
    public Integer getTotalQuantityByDonor(Long donorId) {
        return getDonationsByDonor(donorId)
                .stream()
                .mapToInt(Donation::getQuantity)
                .sum();
    }

    // 🔹 View all donations claimed by NGO
    public List<Donation> getDonationsByNgo(Long ngoId) {
        NGO ngo = ngoRepository.findById(ngoId)
                .orElseThrow(() -> new RuntimeException("NGO not found"));
        return donationRepository.findByNgo(ngo);
    }

    // 🔹 Get total quantity claimed by NGO
    public Integer getTotalQuantityByNgo(Long ngoId) {
        return getDonationsByNgo(ngoId)
                .stream()
                .mapToInt(Donation::getQuantity)
                .sum();
    }

    // 🔹 Donor-wise report
    public Map<String, Integer> getDonorWiseReport() {
        return donorRepository.findAll().stream()
                .collect(Collectors.toMap(
                        Donor::getOrganizationName, // assuming donor has org name
                        donor -> donationRepository.findByDonor(donor)
                                .stream().mapToInt(Donation::getQuantity).sum()
                ));
    }

    // 🔹 NGO-wise report
    public Map<String, Integer> getNgoWiseReport() {
        return ngoRepository.findAll().stream()
                .collect(Collectors.toMap(
                        NGO::getOrganizationName, // assuming ngo has org name
                        ngo -> donationRepository.findByNgo(ngo)
                                .stream().mapToInt(Donation::getQuantity).sum()
                ));
    }
}
