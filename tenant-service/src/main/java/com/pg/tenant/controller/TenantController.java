package com.pg.tenant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.pg.tenant.entity.Tenant;
import com.pg.tenant.service.TenantService;

@RestController
@RequestMapping("/tenants")
public class TenantController {

    @Autowired
    private TenantService tenantService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Tenant createTenant(@RequestBody Tenant tenant) {
        return tenantService.createTenant(tenant);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<Tenant> getAllTenants() {
        return tenantService.getAllTenants();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Tenant getTenantById(@PathVariable Long id) {
        return tenantService.getTenantById(id);
    }

    @GetMapping("/email/{email}")
    @PreAuthorize("hasRole('ADMIN') or #email == authentication.name")
    public Tenant getTenantByEmail(@PathVariable String email,
                                   Authentication authentication) {
        return tenantService.getTenantByEmail(email);
    }

    @PutMapping("/vacate/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Tenant vacateTenant(@PathVariable Long id) {
        return tenantService.vacateTenant(id);
    }
    
    // for admin dashboard
    @GetMapping("/count")
    public long countTenants() {
        return tenantService.getAllTenants().size();
    }

}
