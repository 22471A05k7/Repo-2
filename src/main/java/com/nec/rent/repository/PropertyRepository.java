package com.nec.rent.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nec.rent.entity.Property;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long> {
	
	

}
