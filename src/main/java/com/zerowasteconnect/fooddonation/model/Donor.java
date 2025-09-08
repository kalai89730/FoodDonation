package com.zerowasteconnect.fooddonation.model;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "donor")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Donor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long donorId;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false, unique = true)
    @JsonIgnoreProperties({"donor", "password", "authorities"}) // avoid circular reference & sensitive info
    private Users user;

    private String address;
    private String phone;
    private Integer totalDonations = 0;
    private String organizationName;

}