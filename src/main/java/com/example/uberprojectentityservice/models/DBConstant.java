package com.example.uberprojectentityservice.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DBConstant extends BaseModel{

    @Column(nullable = false, unique = true)
    private String name;

    private String value;
}
