package com.zerowasteconnect.fooddonation.controller;

import com.zerowasteconnect.fooddonation.model.Donation;
import com.zerowasteconnect.fooddonation.model.NGO;
import com.zerowasteconnect.fooddonation.service.DonationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/donations")
@CrossOrigin(origins = "*")
public class DonationController {

    @Autowired
    private DonationService donationService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('DONOR')")
    public Donation createDonation(@RequestBody Donation donation) {
        return donationService.createDonation(donation);
    }

    @GetMapping("/donor/{donorId}")
    @PreAuthorize("hasRole('DONOR')")
    public List<Donation> getByDonor(@PathVariable Long donorId) {
        return donationService.getDonationsByDonor(donorId);
    }

    @GetMapping("/available")
    @PreAuthorize("hasRole('NGO')")
    public List<Donation> getAvailableDonations() {
        return donationService.getAvailableDonations();
    }

    @PostMapping("/claim/{donationId}")
    @PreAuthorize("hasRole('NGO')")
    public Donation claimDonation(@PathVariable Long donationId, @RequestBody NGO ngo) {
        return donationService.claimDonation(donationId, ngo);
    }
}
