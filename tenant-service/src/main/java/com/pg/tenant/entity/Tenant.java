package com.pg.tenant.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "tenants")
public class Tenant {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	private String email;
	private String phone;
	
	private Long roomId;
	
	private String status;
	
	private LocalDate joinDate;
	
	@PrePersist
    public void setDefaults() {
        this.joinDate = LocalDate.now();
        this.status = "ACTIVE";
    }

	

}
