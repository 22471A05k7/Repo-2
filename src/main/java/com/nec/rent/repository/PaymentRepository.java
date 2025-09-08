package com.nec.rent.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nec.rent.entity.Payment;

public interface PaymentRepository  extends JpaRepository<Payment,Long>{

}
