package com.nec.rent.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.nec.rent.entity.Payment;
import com.nec.rent.entity.PaymentHistory;
import com.nec.rent.repository.PaymentHistoryRepository;
import com.nec.rent.repository.PaymentRepository;

@Service
public class PaymentService {
	

	    private PaymentRepository paymentRepository;
	    private PaymentHistoryRepository historyRepository;

	    // ✅ Constructor Injection (recommended over field injection)
	    public PaymentService(PaymentRepository paymentRepository, PaymentHistoryRepository historyRepository) {
	        this.paymentRepository = paymentRepository;
	        this.historyRepository = historyRepository;
	    }

	    public Payment createPayment(Payment payment) {
	        payment.setPaymentDate(LocalDateTime.now());
	        Payment saved = paymentRepository.save(payment);

	        saveHistory(saved, "CREATED");
	        return saved;
	    }

	    public Payment updatePayment(Long id, Payment updatedPayment) {
	        return paymentRepository.findById(id).map(existing -> {
	            existing.setPayerName(updatedPayment.getPayerName());
	            existing.setMethod(updatedPayment.getMethod());
	            existing.setAmount(updatedPayment.getAmount());
	            existing.setStatus(updatedPayment.getStatus());

	            Payment saved = paymentRepository.save(existing);
	            saveHistory(saved, "UPDATED");
	            return saved;
	        }).orElseThrow(() -> new RuntimeException("Payment not found"));
	    }

	    public List<Payment> getAllPayments() {
	        return paymentRepository.findAll();
	    }

	    public Optional<Payment> getPaymentById(Long id) {
	        return paymentRepository.findById(id);
	    }

	    public void deletePayment(Long id) {
	        paymentRepository.findById(id).ifPresent(payment -> {
	            saveHistory(payment, "DELETED");
	            paymentRepository.deleteById(id);
	        });
	    }

	    public List<PaymentHistory> getHistoryByPaymentId(Long paymentId) {
	        return historyRepository.findByPaymentId(paymentId);
	    }

	    private void saveHistory(Payment payment, String action) {
	        PaymentHistory history = new PaymentHistory();
	        history.setAction(action);
	        history.setAmount(payment.getAmount());
	        history.setStatus(payment.getStatus());
	        history.setPayment(payment);
	        history.setActionDate(LocalDateTime.now());

	        historyRepository.save(history);
	    }
	

}
