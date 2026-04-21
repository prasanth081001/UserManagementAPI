package com.example.UserManagementAPI.Service;

import com.example.UserManagementAPI.Model.CustomerEntity;
import com.example.UserManagementAPI.Repository.CustomerRepositry;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManagementService {
    private final CustomerRepositry repository;

    public ManagementService(CustomerRepositry repository) {
        this.repository = repository;
    }

    public CustomerEntity addUser(CustomerEntity customer) {
        return repository.save(customer);
    }

    public List<CustomerEntity> fetchAllUsers() {
        return repository.findAll();
    }

    public CustomerEntity fetchUser(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Requested user not available"));
    }

    public CustomerEntity modifyUser(Long id, CustomerEntity updatedData) {

        CustomerEntity existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Requested user not available"));

        existing.setFullName(updatedData.getFullName());
        existing.setEmailAddress(updatedData.getEmailAddress());
        existing.setLocation(updatedData.getLocation());

        return repository.save(existing);
    }

    public String removeUser(Long id) {

        CustomerEntity data = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Requested user not available"));

        repository.delete(data);

        return "User record removed";
    }
}
