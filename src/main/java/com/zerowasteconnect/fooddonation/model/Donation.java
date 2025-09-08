//package com.zerowasteconnect.fooddonation.model;
//
//import jakarta.persistence.*;
//import lombok.*;
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "donation")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class Donation {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long donationId;
//
//    @ManyToOne
//    @JoinColumn(name = "donor_id", nullable = false)
//    private Donor donor;
//
//    @ManyToOne
//    @JoinColumn(name = "ngo_id")
//    private NGO ngo;  // who claimed the donation (nullable until claimed)
//
//    private String foodDescription;
//    private int quantity;
//    private String pickupAddress;
//    private LocalDateTime expiryTime;
//
//    @Enumerated(EnumType.STRING)
//    private FoodStatus status = FoodStatus.AVAILABLE;
//
//    private LocalDateTime createdAt = LocalDateTime.now();
//}
package com.zerowasteconnect.fooddonation.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
        import lombok.*;
        import java.time.LocalDateTime;

@Entity
@Table(name = "donation")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Donation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long donationId;

    @ManyToOne
    @JoinColumn(name = "donor_id", nullable = false)
    @JsonIgnoreProperties({"user"}) // avoids circular ref when serializing Donor → Users
    private Donor donor;

    @ManyToOne
    @JoinColumn(name = "ngo_id")
    @JsonIgnoreProperties({"user", "claimedDonations"}) // avoids circular ref when serializing NGO → User/Donations
    private NGO ngo;  // nullable until claimed


    @Column(name = "food_description")
    private String foodDescription;

    @Column(name = "pickup_address")
    private String pickupAddress;

    private int quantity;

    @Column(name = "expiry_time")
    private LocalDateTime expiryTime;

    @Enumerated(EnumType.STRING)
    private FoodStatus status = FoodStatus.AVAILABLE;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
