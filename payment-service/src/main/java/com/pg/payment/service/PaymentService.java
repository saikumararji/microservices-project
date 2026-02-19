package com.pg.payment.service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.pg.payment.dto.DashboardResponse;
import com.pg.payment.entity.Payment;
import com.pg.payment.feign.TenantClient;
import com.pg.payment.repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private TenantClient tenantClient;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HttpServletRequest request;

    public Payment createPayment(Payment payment) {

        Object tenant = tenantClient.getTenantById(payment.getTenantId());

        if (tenant == null) {
            throw new RuntimeException("Tenant not found");
        }

        payment.setPaymentDate(LocalDate.now());
        payment.setMonth(YearMonth.now().toString());

        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public List<Payment> getPaymentsByTenant(Long tenantId) {
        return paymentRepository.findByTenantId(tenantId);
    }

    public List<Payment> getPendingPayments() {
        return paymentRepository.findByStatus("PENDING");
    }

    public DashboardResponse getDashboardData() {

        String token = request.getHeader("Authorization");

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<Long> tenantResponse =
                restTemplate.exchange(
                        "http://localhost:8082/tenants/count",
                        HttpMethod.GET,
                        entity,
                        Long.class
                );

        Long totalTenants = tenantResponse.getBody();

        ResponseEntity<List> roomResponse =
                restTemplate.exchange(
                        "http://localhost:8083/rooms",
                        HttpMethod.GET,
                        entity,
                        List.class
                );

        List<?> rooms = roomResponse.getBody();

        long totalRooms = rooms.size();

        long occupiedRooms =
                rooms.stream()
                     .filter(r -> ((java.util.Map<?, ?>) r)
                             .get("occupiedBeds").equals(1))
                     .count();

        long availableRooms = totalRooms - occupiedRooms;

        double totalRevenue =
                paymentRepository.sumPaidAmount() == null
                        ? 0.0
                        : paymentRepository.sumPaidAmount();

        long pendingPayments =
                paymentRepository.countByStatus("PENDING");

        return new DashboardResponse(
                totalTenants,
                totalRooms,
                occupiedRooms,
                availableRooms,
                totalRevenue,
                pendingPayments
        );
    }
}
