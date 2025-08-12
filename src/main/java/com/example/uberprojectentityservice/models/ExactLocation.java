package com.example.uberprojectentityservice.models;


import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExactLocation extends BaseModel {

    private String latitude;
    private String longitude;
}