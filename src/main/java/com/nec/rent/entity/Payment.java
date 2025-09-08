package com.nec.rent.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Payment {
	


	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String payerName;

	    private String method;   // e.g., UPI, Card, NetBanking
	public Payment() {}
	    public Payment(Long id, String payerName, String method, Double amount, String status, LocalDateTime paymentDate) {
			super();
			this.id = id;
			this.payerName = payerName;
			this.method = method;
			this.amount = amount;
			this.status = status;
			this.paymentDate = paymentDate;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getPayerName() {
			return payerName;
		}

		public void setPayerName(String payerName) {
			this.payerName = payerName;
		}

		public String getMethod() {
			return method;
		}

		public void setMethod(String method) {
			this.method = method;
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

		public LocalDateTime getPaymentDate() {
			return paymentDate;
		}

		public void setPaymentDate(LocalDateTime paymentDate) {
			this.paymentDate = paymentDate;
		}

		private Double amount;

	    private String status;   // e.g., SUCCESS, FAILED, PENDING

	    private LocalDateTime paymentDate;
	}
	
	


