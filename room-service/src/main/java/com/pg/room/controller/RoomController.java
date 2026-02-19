package com.pg.room.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pg.room.entity.Room;
import com.pg.room.service.RoomService;

@RestController
@RequestMapping("/rooms")
public class RoomController {

	@Autowired
    private RoomService roomService;
	
	@PostMapping
	public Room createRoom(@RequestBody Room room) {
		
		return roomService.createRoom(room);
	}
	
	@GetMapping
	public List<Room> getAllRooms(){
		
		return roomService.getAllRooms();
	}
	
	@GetMapping("/{id}")
	public Room getRoomById(@PathVariable Long id) {
		
		return roomService.getRoomById(id);
	}
	
	@PutMapping("/assign/{id}")
	public Room assignBed(@PathVariable Long id) {
		
		return roomService.assignBed(id);
	}
	
	@PutMapping("/vacate/{id}")
    public Room vacateBed(@PathVariable Long id) {
        return roomService.vacateBed(id);
    }
}
