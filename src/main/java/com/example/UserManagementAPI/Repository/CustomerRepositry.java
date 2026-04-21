package com.example.UserManagementAPI.Repository;

import com.example.UserManagementAPI.Model.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepositry extends JpaRepository<CustomerEntity,Long> {
}
