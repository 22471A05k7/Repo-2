package com.nec.rent.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class PaymentHistory {
	
	public PaymentHistory() {}
	    public PaymentHistory(Long id, String action, Double amount, String status, LocalDateTime actionDate,
				Payment payment) {
			super();
			this.id = id;
			this.action = action;
			this.amount = amount;
			this.status = status;
			this.actionDate = actionDate;
			this.payment = payment;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getAction() {
			return action;
		}

		public void setAction(String action) {
			this.action = action;
		}

		public Double getAmount() {
			return amount;
		}

		public void setAmount(Double amount) {
			this.amount = amount;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public LocalDateTime getActionDate() {
			return actionDate;
		}

		public void setActionDate(LocalDateTime actionDate) {
			this.actionDate = actionDate;
		}

		public Payment getPayment() {
			return payment;
		}

		public void setPayment(Payment payment) {
			this.payment = payment;
		}

		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String action;   // CREATED, UPDATED, DELETED, STATUS_CHANGED

	    private Double amount;

	    private String status;

	    private LocalDateTime actionDate;

	    @ManyToOne
	    @JoinColumn(name = "payment_id", nullable = false)
	    private Payment payment;
	
	
	

}
