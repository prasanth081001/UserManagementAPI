package com.example.UserManagementAPI.Controller;

import com.example.UserManagementAPI.Model.CustomerEntity;
import com.example.UserManagementAPI.Service.ManagementService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/service/users")
public class CustomerController {

    private final ManagementService service;

    public CustomerController(ManagementService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CustomerEntity> create(@Valid @RequestBody CustomerEntity customer) {
        return new ResponseEntity<>(service.addUser(customer), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerEntity> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.fetchUser(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerEntity> update(@PathVariable Long id,
                                           @Valid @RequestBody CustomerEntity customer) {
        return ResponseEntity.ok(service.modifyUser(id, customer));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return ResponseEntity.ok(service.removeUser(id));
    }
}
