package com.nec.rent.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Property {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String propertyName;
	    private String address;
	    private String type; // e.g., Apartment, House, etc.
	    private Double rentAmount;
	    private String description; // e.g., "Rented" or "Available"

	    // Getters and setters

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getPropertyName() {
	        return propertyName;
	    }

	    public void setPropertyName(String propertyName) {
	        this.propertyName = propertyName;
	    }

	    public String getAddress() {
	        return address;
	    }

	    public void setAddress(String address) {
	        this.address = address;
	    }

	    public String getType() {
	        return type;
	    }

	    public void setType(String type) {
	        this.type = type;
	    }

	    public Double getRentAmount() {
	        return rentAmount;
	    }

	    public void setRentAmount(Double rentAmount) {
	        this.rentAmount = rentAmount;
	    }

	    public String getDescription() {
	        return description;
	    }

	    public void setDescription(String description) {
	        this.description = description;
	    }

}
