package com.project.bookmyshow.dto;

public record BookingResponse(
		
	long bookingId,
	String customerName,
	String movieName,
	int tickets,
	double totalAmount,
	String message
	) {
	
	

}
