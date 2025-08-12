package com.example.uberprojectentityservice.models;


import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import lombok.*;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NamedLocation extends  BaseModel {

    @OneToOne
    private ExactLocation exactLocation;

    private String name;
    private String zipcode;
    private String country;
    private String city;
    private String state;

}
