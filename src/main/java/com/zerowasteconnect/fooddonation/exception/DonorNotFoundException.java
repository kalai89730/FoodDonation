package com.zerowasteconnect.fooddonation.exception;

public class DonorNotFoundException extends RuntimeException {
    public DonorNotFoundException(Long id) {
        super("Donor not found with id/userId: " + id);
    }
}