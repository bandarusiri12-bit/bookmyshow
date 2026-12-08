package com.project.bookmyshow.service;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.project.bookmyshow.dto.*;
import com.project.bookmyshow.entity.*;
import com.project.bookmyshow.repository.*;



@Service

public class BookingService {

	
	private final MovieRepository movieRepository;
	private final BookingRepository bookingRepository;
	
	public BookingService(MovieRepository movieRepository, BookingRepository bookingRepository) {
		this.movieRepository=movieRepository;
		this.bookingRepository=bookingRepository;
		
	}
	
	@Transactional
	
	public BookingResponse bookTickets(BookingRequest request) {
		// Find a movie
		
		Movie movie =movieRepository.findById(request.movieId()).orElseThrow(()-> new RuntimeException("Movie not found"));
		
		
		// Step 2 Validate Tickets
		
		if(request.tickets()<=0) {
			
			throw new RuntimeException("tickets must greater than zero");
		}
			
			// step3 Check Available Seats
			
			if(movie.getAvailableSeats()<request.tickets()) {
				throw new RuntimeException("no enough seats available");
			}
			
			//step4 Calculate Amount
			
			double totalAmount=movie.getPrice()*request.tickets();
			
			//step5 Check available seats
			
			movie.setAvailableSeats(movie.getAvailableSeats()-request.tickets());
			
			movieRepository.save(movie);
			
			//step6 Create Booking
			
			Booking booking=new Booking();
			booking.setCustomerName(request.customerName());
			booking.setTickets(request.tickets());
			booking.setTotalAmount(totalAmount);
			booking.setMovie(movie);
			
			Booking savedBooking=bookingRepository.save(booking);
			
			
			//step7 Return Response
			
			return new BookingResponse(
					savedBooking.getId(),
					savedBooking.getCustomerName(),
					movie.getMovieName(),
					savedBooking.getTickets(),
					savedBooking.getTotalAmount(),
					"Tickets booked successfully"
					);
				
					
					
					
		}
	
	@Transactional
	
	public String cancelBooking(Long bookingId) {
		// step1 find booking
		Booking booking =bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found"));
		
		//step2 get Associated movie
		Movie movie=booking.getMovie();
		
		//step3 restore available seats
		
		movie.setAvailableSeats(movie.getAvailableSeats()+booking.getTickets());
		movieRepository.save(movie);
		
		//step4 delete booking
		
		bookingRepository.delete(booking);
		return "Booking cancelled successfully";
		
	}
	
		
	}
