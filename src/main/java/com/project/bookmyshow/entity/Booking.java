package com.project.bookmyshow.entity;
import jakarta.persistence.*;


@Entity
@Table (name="Bookings")
public class Booking {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	
	private int id;
	private String customerName;
	private int tickets;
	private double totalAmount;
	
	@ManyToOne // multiple bookings can belong to one move 
	@JoinColumn (name="movie_id") // creates the foreign column and movie_id references the primary key of movie tables 
	private Movie movie;
	
	public Booking() {
		
		// generate getter and setter
	
	}
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public int getTickets() {
		return tickets;
	}

	public void setTickets(int tickets) {
		this.tickets = tickets;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Movie getMovie() {
		return movie;
	}

	public void setMovie(Movie movie) {
		this.movie = movie;
	
	}
	
	}
