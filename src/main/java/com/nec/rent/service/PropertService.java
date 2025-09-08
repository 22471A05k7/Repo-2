package com.nec.rent.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nec.rent.entity.Property;
import com.nec.rent.repository.PropertyRepository;

@Service
public class PropertService {
	 @Autowired
	    private PropertyRepository propertyRepository;

	    public Property createProperty(Property property) {
	        return propertyRepository.save(property);
	    }

	    public List<Property> getAllProperties() {
	        return propertyRepository.findAll();
	    }

	    public Optional<Property> getPropertyById(Long id) {
	        return propertyRepository.findById(id);
	    }

	    public Property updateProperty(Long id, Property propertyDetails) {
	        Property property = propertyRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Property not found for this id :: " + id));

	        property.setPropertyName(propertyDetails.getPropertyName());
	        property.setAddress(propertyDetails.getAddress());
	        property.setType(propertyDetails.getType());
	        property.setRentAmount(propertyDetails.getRentAmount());
	        property.setDescription(propertyDetails.getDescription());

	        return propertyRepository.save(property);
	    }

	    public void deleteProperty(Long id) {
	        Property property = propertyRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Property not found for this id :: " + id));
	        propertyRepository.delete(property);
	    }


}
