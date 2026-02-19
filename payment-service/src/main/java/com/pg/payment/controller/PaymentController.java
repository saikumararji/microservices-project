package com.pg.payment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pg.payment.dto.DashboardResponse;
import com.pg.payment.entity.Payment;
import com.pg.payment.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {
	
	@Autowired
	private PaymentService paymentService;
	
	
	@PostMapping
	public Payment createPayment(@RequestBody Payment payment) {
		
		return paymentService.createPayment(payment);
	}
	
	
	@GetMapping("/")
	public List<Payment> getAllPayments(){
		
		return paymentService.getAllPayments();
	
	}
	
	
	@GetMapping("/tenant/{tenantId}")
	public List<Payment> getPaymentsByTenant(@PathVariable Long tenantId){
		
		return paymentService.getPaymentsByTenant(tenantId);
	}
	
	
	@GetMapping("/pending")
	public List<Payment> getPendingPayments(){
	
		return paymentService.getPendingPayments();
	}
	
	
	//for admin dashboard
	
	@GetMapping("/dashboard")
	@PreAuthorize("hasAuthority('ADMIN')")
	public DashboardResponse getDashboard() {
	    return paymentService.getDashboardData();
	}

}
