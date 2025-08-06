package com.flatbuddy.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Property")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long propertyid;

    private int capacity;

    @ManyToOne
    @JoinColumn(name = "cityid", nullable = false)
    private City city;

    @Column(length = 50)
    private String flattype;

    @Column(length = 255)
    private String location;

    @Column(length = 255)
    private String amenities;

    @Column(length = 10000)
    private String photos;

    private float rent;

    @Builder.Default
    private int status = 0;
}
