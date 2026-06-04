package com.example.crudApp.entity;

import jakarta.persistence.*;
import lombok.Data;




@Data
@Entity
@Table(name = "customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private String Phone;

    private String address;

    public Customer orEla() {
        return null;
    }
}
