package com.nec.rent.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nec.rent.entity.Tenant;
import com.nec.rent.repository.TenantRepository;

@RestController
@RequestMapping("/api/tenants")
@CrossOrigin(origins = "http://localhost:3000")

public class TenantController {
	@Autowired
	 private TenantRepository tenantRepository;

	    // Create a new tenant
	    @PostMapping
	    public Tenant createTenant(@RequestBody Tenant tenant) {
	        return tenantRepository.save(tenant);
	    }

	    // Get all tenants
	    @GetMapping
	    public List<Tenant> getAllTenants() {
	        return tenantRepository.findAll();
	    }

	    // Get a tenant by ID
	    @GetMapping("/{id}")
	    public ResponseEntity<Tenant> getTenantById(@PathVariable Long id) {
	        Optional<Tenant> tenant = tenantRepository.findById(id);
	        return tenant.map(ResponseEntity::ok)
	                     .orElse(ResponseEntity.notFound().build());
	    }

	    // Update a tenant
	    @PutMapping("/{id}")
	    public ResponseEntity<Tenant> updateTenant(
	            @PathVariable Long id,
	            @RequestBody Tenant tenantDetails) {

	        Optional<Tenant> optionalTenant = tenantRepository.findById(id);
	        if (!optionalTenant.isPresent()) {
	            return ResponseEntity.notFound().build();
	        }

	        Tenant tenant = optionalTenant.get();
	        tenant.setName(tenantDetails.getName());
	        tenant.setEmail(tenantDetails.getEmail());
	        tenant.setPhone(tenantDetails.getPhone());
	        tenant.setStartTime(tenantDetails.getStartTime());
	        tenant.setEndTime(tenantDetails.getEndTime());
	        tenant.setRentAmount(tenantDetails.getRentAmount());

	        Tenant updatedTenant = tenantRepository.save(tenant);
	        return ResponseEntity.ok(updatedTenant);
	    }

	    // Delete a tenant
	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteTenant(@PathVariable Long id) {
	        if (!tenantRepository.existsById(id)) {
	            return ResponseEntity.notFound().build();
	        }
	        tenantRepository.deleteById(id);
	        return ResponseEntity.noContent().build();
	    
	}

}
