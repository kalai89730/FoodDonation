package com.zerowasteconnect.fooddonation.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "ngo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NGO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ngoId;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false, unique = true)
    @JsonIgnoreProperties({"password", "authorities"})
    private Users user;
    private String ngoName;
    private String registrationNumber; // govt registration ID
    private String contactPerson;
    private String contactNumber;
    private String address;
    private boolean verified = false;  // Approved by admin
    private String OrganizationName;
    @OneToMany(mappedBy = "ngo")
    private List<Donation> claimedDonations;  // NGOs can claim many donations


}
