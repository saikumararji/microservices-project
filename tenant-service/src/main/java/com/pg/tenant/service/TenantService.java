package com.pg.tenant.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.pg.tenant.dto.RoomResponse;
import com.pg.tenant.entity.Tenant;
import com.pg.tenant.repository.TenantRepository;

@Service
public class TenantService {
	
	@Autowired
	private TenantRepository tenantRepository;
	
	@Autowired
	private RestTemplate restTemplate;

	public Tenant createTenant(Tenant tenant) {

	    // Call Room Service to get all rooms
	    String roomServiceUrl = "http://localhost:8083/rooms";

	    RoomResponse[] rooms = restTemplate.getForObject(roomServiceUrl, RoomResponse[].class);

	    if (rooms == null || rooms.length == 0) {
	        throw new RuntimeException("No rooms available");
	    }

	    // Find first available room
	    for (RoomResponse room : rooms) {

	        if (room.getOccupiedBeds() < room.getCapacity()) {

	            // 3️⃣ Assign room using room-service assign API
	            String assignUrl = "http://localhost:8083/rooms/assign/" + room.getId();

	            restTemplate.put("http://localhost:8083/rooms/assign/" + room.getId(), null);

	            // 4️⃣ Set roomId in tenant
	            tenant.setRoomId(room.getId());

	            // 5️⃣ Save tenant
	            return tenantRepository.save(tenant);
	        }
	    }

	    throw new RuntimeException("All rooms are full");
	}

	
	public List<Tenant> getAllTenants(){
		
		return tenantRepository.findAll();
	}
	
	public Tenant getTenantById(Long id) {
		
		return tenantRepository.findById(id)
				.orElseThrow(()-> new RuntimeException("Tenant not found"));
	}
	
	public Tenant getTenantByEmail(String email) {
        return tenantRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));
    }
	
	public Tenant vacateTenant(Long Id) {
		
		Tenant tenant = getTenantById(Id);
		tenant.setStatus("VACATED");
		
		return tenantRepository.save(tenant);
	}

}
