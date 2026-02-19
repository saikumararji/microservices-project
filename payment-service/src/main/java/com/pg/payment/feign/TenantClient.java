package com.pg.payment.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name ="TENANT-SERVICE")
public interface TenantClient {
	
	@GetMapping("/tenants/{id}")
	Object getTenantById(@PathVariable("id") Long id);

}
