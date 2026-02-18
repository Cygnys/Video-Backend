package com.myapp.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "admin")
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "user_name", unique = true, nullable = false)
    private String userName;   // EMAIL / LOGIN

    @Column(nullable = false)
    private String name;       // DISPLAY NAME

    @Column(nullable = false)
    private String password;
}
