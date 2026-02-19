package com.pg.payment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.pg.payment.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
	
	List<Payment> findByTenantId(Long tenantId);
	List<Payment> findByStatus(String status);
	
	@Query("SELECT SUM(p.amount) FROM Payment p WHERE p.status = 'PAID'")
	Double sumPaidAmount();

	long countByStatus(String status);

}
