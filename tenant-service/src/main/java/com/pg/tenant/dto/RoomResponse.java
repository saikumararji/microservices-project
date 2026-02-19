package com.pg.tenant.dto;

import lombok.Data;

@Data
public class RoomResponse {

    private Long id;
    private String roomNumber;
    private int capacity;
    private int occupiedBeds;
    private String status;

}
