package com.example.hotel.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private String roomType;
    private LocalDate checkin;
    private LocalDate checkout;
    private Integer guests;

    // getters and setters
}
