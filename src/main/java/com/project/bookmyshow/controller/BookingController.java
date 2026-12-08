package com.project.bookmyshow.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.project.bookmyshow.dto.*;
import com.project.bookmyshow.entity.Booking;
import com.project.bookmyshow.service.BookingService;
import com.project.bookmyshow.repository.BookingRepository;

@RestController
@RequestMapping("/api/bookings")


public class BookingController {

	private final BookingService bookingService;
	private final BookingRepository bookingRepository;
	
	public BookingController(BookingService bookingService ,BookingRepository bookingRepository) {
		this.bookingService=bookingService;
		this.bookingRepository=bookingRepository;
		
		
		
	}
	
	@PostMapping
	
	public BookingResponse bookTickets(@RequestBody BookingRequest request) {
		return bookingService.bookTickets(request);
	}
	
	@GetMapping
	
	public List<Booking> getAllBookings(){
		return bookingRepository.findAll();
	}
	
	@GetMapping("/{id}")
	
	public Booking getBookingByid(@PathVariable Long id) {
		return bookingRepository.findById(id).orElseThrow(() -> new RuntimeException("Booking not found")); 
		
	}
	
	@GetMapping("/movie/{movieId}")
	
	public List<Booking> getBookingsByMovie(@PathVariable Long movieId) {
		return bookingRepository.findByMovieId(movieId);
	}
	
	@DeleteMapping("/{id}")
	
	public String cancelBooking(@PathVariable Long id) {
		return bookingService.cancelBooking(id);
	}
	
}

