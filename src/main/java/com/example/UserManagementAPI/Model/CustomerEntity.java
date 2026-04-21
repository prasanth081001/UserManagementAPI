package com.example.UserManagementAPI.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "customer_info")
public class CustomerEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @NotBlank(message = "Full name is mandatory")
    private String fullName;

    @Email(message = "Please enter valid email")
    @NotBlank(message = "Email cannot be empty")
    private String emailAddress;

    @NotBlank(message = "Location is required")
    private String location;

    public CustomerEntity() {
        super();
    }

    public CustomerEntity(Long userId, String fullName, String emailAddress, String location) {
        super();
        this.userId = userId;
        this.fullName = fullName;
        this.emailAddress = emailAddress;
        this.location = location;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}







