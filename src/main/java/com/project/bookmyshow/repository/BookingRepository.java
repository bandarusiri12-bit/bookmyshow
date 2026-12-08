package com.project.bookmyshow.repository;

import java.util.List; // List is a interface in Java Collections we can used this to store for multiple booking objects
import org.springframework.data.jpa.repository.JpaRepository;
import com.project.bookmyshow.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking,Long> {
	
	List<Booking> findByMovieId(long MovieId); //  findByMovieId is a derived query method. Spring Data JPA generates the query based on the entity relationship
	
// List<Booking> means it returns multiple booking records
// findByMovieId(long MovieId) based on MovieId it finds the bookings
// find all bookings related to that movie and return them as a List
	
}
