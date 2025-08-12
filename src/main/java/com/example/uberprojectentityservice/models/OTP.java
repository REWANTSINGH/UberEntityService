package com.example.uberprojectentityservice.models;


import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OTP extends BaseModel{

    private String code;

    private String sentToNumber;
}
