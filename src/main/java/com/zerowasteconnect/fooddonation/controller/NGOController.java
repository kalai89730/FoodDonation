package com.zerowasteconnect.fooddonation.controller;


import com.zerowasteconnect.fooddonation.model.*;
import com.zerowasteconnect.fooddonation.service.NGOService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ngo")
@CrossOrigin(origins = "*")
public class NGOController {

    @Autowired
    private NGOService ngoService;

    @PostMapping("/register")
    public NGO registerNGO(@RequestBody NGO ngo) {
        return ngoService.registerNGO(ngo);
    }

    @GetMapping("/donations")
    public List<Donation> getAvailableDonations() {
        return ngoService.viewAvailableDonations();
    }

    @PostMapping("/{ngoId}/claim/{donationId}")
    public Donation claimDonation(@PathVariable Long ngoId, @PathVariable Long donationId) {
        return ngoService.claimDonation(ngoId, donationId);
    }

    @PostMapping("/create/{userId}")
    public ResponseEntity<NGO> createNGO(@PathVariable Long userId) {
        NGO ngo = ngoService.registerNGO(userId);
        return ResponseEntity.ok(ngo);
    }

    @GetMapping("/requests/{ngoId}")
    public ResponseEntity<List<Donation>> getRequests(@PathVariable Long ngoId) {
        NGO ngo = ngoService.getNGOByUserId(ngoId);
        if (ngo == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(ngo.getClaimedDonations());
    }
    @GetMapping("/byUser/{userId}")
    public ResponseEntity<NGO> getNGOByUser(@PathVariable Long userId) {
        NGO ngo = ngoService.getNGOByUserId(userId);
        if (ngo == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(ngo);
    }


}
