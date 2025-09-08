package com.zerowasteconnect.fooddonation.controller;

import com.zerowasteconnect.fooddonation.model.Donor;
import com.zerowasteconnect.fooddonation.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/donor")
@CrossOrigin(origins = "*")
@PreAuthorize("hasRole('DONOR')")
public class DonorController {

    @Autowired
    private DonorService donorService;

    @PostMapping("/create/{userId}")
    public Donor createDonor(@PathVariable Long userId, @RequestBody Donor donor) {
        return donorService.saveDonor(userId, donor.getAddress(), donor.getPhone());
    }

    @GetMapping("/{userId}")
    public Donor getDonor(@PathVariable Long userId) {
        return donorService.getDonorByUserId(userId);
    }

    @PutMapping("/update/{userId}")
    public Donor updateDonor(@PathVariable Long userId, @RequestBody Donor donor) {
        return donorService.updateDonorByUserId(userId, donor.getAddress(), donor.getPhone());
    }
}
