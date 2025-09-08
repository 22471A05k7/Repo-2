package com.nec.rent.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nec.rent.entity.Tenant;
import com.nec.rent.repository.TenantRepository;

@Service
public class TenantService {
	@Autowired
	    private TenantRepository tenantRepository;

	    // Create or save tenant
	    public Tenant saveTenant(Tenant tenant) {
	        return tenantRepository.save(tenant);
	    }

	    // Get all tenants
	    public List<Tenant> getAllTenants() {
	        return tenantRepository.findAll();
	    }

	    // Get tenant by ID
	    public Optional<Tenant> getTenantById(Long id) {
	        return tenantRepository.findById(id);
	    }

	    // Update tenant
	    public Tenant updateTenant(Long id, Tenant tenantDetails) {
	        Optional<Tenant> optionalTenant = tenantRepository.findById(id);
	        if (!optionalTenant.isPresent()) {
	            return null; // Or throw an exception
	        }
	        Tenant tenant = optionalTenant.get();
	        tenant.setName(tenantDetails.getName());
	        tenant.setEmail(tenantDetails.getEmail());
	        tenant.setPhone(tenantDetails.getPhone());
	        tenant.setStartTime(tenantDetails.getStartTime());
	        tenant.setEndTime(tenantDetails.getEndTime());
	        tenant.setRentAmount(tenantDetails.getRentAmount());

	        return tenantRepository.save(tenant);
	    }

	    // Delete tenant
	    public boolean deleteTenant(Long id) {
	        if (!tenantRepository.existsById(id)) {
	            return false;
	        }
	        tenantRepository.deleteById(id);
	        return true;
	    
	}


}
