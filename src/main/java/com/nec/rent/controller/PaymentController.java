package com.nec.rent.controller;

import java.util.List;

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

import com.nec.rent.entity.Payment;
import com.nec.rent.entity.PaymentHistory;
import com.nec.rent.service.PaymentService;
@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "http://localhost:3000")

public class PaymentController {
	

	    private PaymentService paymentService;
	    

	    // Spring will automatically inject PaymentService here
	    public PaymentController(PaymentService paymentService) {
	        this.paymentService = paymentService;
	    }


	    @PostMapping
	    public ResponseEntity<Payment> createPayment(@RequestBody Payment payment) {
	        return ResponseEntity.ok(paymentService.createPayment(payment));
	    }

	    @GetMapping
	    public ResponseEntity<List<Payment>> getAllPayments() {
	        return ResponseEntity.ok(paymentService.getAllPayments());
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Payment> getPaymentById(@PathVariable Long id) {
	        return paymentService.getPaymentById(id)
	                .map(ResponseEntity::ok)
	                .orElse(ResponseEntity.notFound().build());
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
	        paymentService.deletePayment(id);
	        return ResponseEntity.noContent().build();
	    }
	    
	    @PutMapping("/{id}")
	    public ResponseEntity<Payment> updatePayment(@PathVariable Long id, @RequestBody Payment payment) {
	        return ResponseEntity.ok(paymentService.updatePayment(id, payment));
	    }

	    @GetMapping("/{id}/history")
	    public ResponseEntity<List<PaymentHistory>> getPaymentHistory(@PathVariable Long id) {
	        return ResponseEntity.ok(paymentService.getHistoryByPaymentId(id));
	    }

	
	

}
