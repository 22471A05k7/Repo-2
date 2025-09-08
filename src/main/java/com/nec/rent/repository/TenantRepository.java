package com.nec.rent.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nec.rent.entity.Tenant;

public interface TenantRepository extends JpaRepository<Tenant, Long> {

}
