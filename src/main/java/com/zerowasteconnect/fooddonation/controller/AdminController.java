package com.zerowasteconnect.fooddonation.controller;

import com.zerowasteconnect.fooddonation.model.Donation;
import com.zerowasteconnect.fooddonation.model.Donor;
import com.zerowasteconnect.fooddonation.model.NGO;
import com.zerowasteconnect.fooddonation.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // 🔹 View all donations
    @GetMapping("/donations")
    public List<Donation> getAllDonations() {
        return adminService.getAllDonations();
    }

    // 🔹 View all donors
    @GetMapping("/donors")
    public List<Donor> getAllDonors() {
        return adminService.getAllDonors();
    }

    // 🔹 View all NGOs
    @GetMapping("/ngos")
    public List<NGO> getAllNgos() {
        return adminService.getAllNgos();
    }

    // 🔹 View all donations of a specific donor
    @GetMapping("/donations/donor/{donorId}")
    public List<Donation> getDonationsByDonor(@PathVariable Long donorId) {
        return adminService.getDonationsByDonor(donorId);
    }

    // 🔹 View total food quantity donated by a donor
    @GetMapping("/donations/donor/{donorId}/quantity")
    public Integer getTotalQuantityByDonor(@PathVariable Long donorId) {
        return adminService.getTotalQuantityByDonor(donorId);
    }

    // 🔹 View all donations claimed by an NGO
    @GetMapping("/donations/ngo/{ngoId}")
    public List<Donation> getDonationsByNgo(@PathVariable Long ngoId) {
        return adminService.getDonationsByNgo(ngoId);
    }

    // 🔹 View total food claimed by an NGO
    @GetMapping("/donations/ngo/{ngoId}/quantity")
    public Integer getTotalQuantityByNgo(@PathVariable Long ngoId) {
        return adminService.getTotalQuantityByNgo(ngoId);
    }

    // 🔹 Summary report: donor-wise total
    @GetMapping("/reports/donors")
    public Map<String, Integer> getDonorWiseReport() {
        return adminService.getDonorWiseReport();
    }

    // 🔹 Summary report: ngo-wise total
    @GetMapping("/reports/ngos")
    public Map<String, Integer> getNgoWiseReport() {
        return adminService.getNgoWiseReport();
    }
}
