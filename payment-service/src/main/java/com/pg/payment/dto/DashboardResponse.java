package com.pg.payment.dto;

public class DashboardResponse {
	
	private Long totalTenants;
	private Long totalRooms;
	private Long occupiedRooms;
	private Long availableRooms;
	private double totalRevenue;
	private Long pendingPayments;
	
	
	public DashboardResponse(Long totalTenants, Long totalRooms, Long occupiedRooms, Long availableRooms,
			double totalRevenue, Long pendingPayments) {
		super();
		this.totalTenants = totalTenants;
		this.totalRooms = totalRooms;
		this.occupiedRooms = occupiedRooms;
		this.availableRooms = availableRooms;
		this.totalRevenue = totalRevenue;
		this.pendingPayments = pendingPayments;
	}


	public Long getTotalTenants() {
		return totalTenants;
	}


	public Long getTotalRooms() {
		return totalRooms;
	}


	public Long getOccupiedRooms() {
		return occupiedRooms;
	}


	public Long getAvailableRooms() {
		return availableRooms;
	}


	public double getTotalRevenue() {
		return totalRevenue;
	}


	public Long getPendingPayments() {
		return pendingPayments;
	}
	
	

}
