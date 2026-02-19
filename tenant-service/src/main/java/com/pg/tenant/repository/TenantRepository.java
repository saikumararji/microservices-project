package com.pg.tenant.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pg.tenant.entity.Tenant;

public interface TenantRepository extends JpaRepository<Tenant, Long> {
	
	Optional<Tenant> findByEmail(String email);
	
	List<Tenant> findByStatus(String status);

}
