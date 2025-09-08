package com.nec.rent.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nec.rent.entity.PaymentHistory;

public interface PaymentHistoryRepository extends JpaRepository<PaymentHistory, Long>{
	 List<PaymentHistory> findByPaymentId(Long paymentId);

	

}
