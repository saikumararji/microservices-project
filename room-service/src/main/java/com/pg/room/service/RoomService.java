package com.pg.room.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pg.room.entity.Room;
import com.pg.room.repository.RoomRepository;

@Service
public class RoomService {
	
	@Autowired
    private RoomRepository roomRepository;

    
    public Room createRoom(Room room) {
        room.setOccupiedBeds(0);
        room.setStatus("AVAILABLE");
        return roomRepository.save(room);
    }

    
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    
    public Room getRoomById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));
    }


    public Room assignBed(Long roomId) {
        Room room = getRoomById(roomId);

        if (room.getOccupiedBeds() >= room.getCapacity()) {
            throw new RuntimeException("Room is already full");
        }

        room.setOccupiedBeds(room.getOccupiedBeds() + 1);

        if (room.getOccupiedBeds() == room.getCapacity()) {
            room.setStatus("FULL");
        }

        return roomRepository.save(room);
    }

  
    public Room vacateBed(Long roomId) {
        Room room = getRoomById(roomId);

        if (room.getOccupiedBeds() <= 0) {
            throw new RuntimeException("Room already empty");
        }

        room.setOccupiedBeds(room.getOccupiedBeds() - 1);
        room.setStatus("AVAILABLE");

        return roomRepository.save(room);
    }

}
