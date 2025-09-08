package com.zerowasteconnect.fooddonation.model;

public enum FoodStatus {
    AVAILABLE,   // Donation is available for NGOs to claim
    CLAIMED,     // Claimed by an NGO
    DELIVERED,   // Delivered to NGO
    EXPIRED      // Auto-marked when expiryTime is passed
}