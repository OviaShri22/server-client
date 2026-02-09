package com.example.transactionservice.Entity;
 
import java.time.LocalDate;
 
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
 
@Entity
@Table(name="transactions")
@NamedQuery(
	    name = "TransactionEntity.getDayWiseTotals",
	    query = "SELECT t.transactionDate, SUM(t.paymentAmount) " +
	            "FROM TransactionEntity t " +
	            "WHERE t.transactionDate BETWEEN :startDate AND :endDate " +
	            "GROUP BY t.transactionDate"
	)
public class TransactionEntity {	    
		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
		@Column
	    private Long customerId;
	    private Double paymentAmount;
	    private LocalDate transactionDate;
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public Long getCustomerId() {
			return customerId;
		}
		public void setCustomerId(Long customerId) {
			this.customerId = customerId;
		}
		public Double getPaymentAmount() {
			return paymentAmount;
		}
		public void setPaymentAmount(Double paymentAmount) {
			this.paymentAmount = paymentAmount;
		}
		public LocalDate getTransactionDate() {
			return transactionDate;
		}
		public void setTransactionDate(LocalDate transactionDate) {
			this.transactionDate = transactionDate;
		}
}