package com.project.bookmyshow.entity;
import jakarta.persistence.*;





@Entity
@Table (name="movies")

public class Movie {

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)

private Long id;
private String movieName;
private String language;
private double price;
private int totalSeats;
private int availableSeats;

public Movie() {
	
	// generates Setter and Getter

}
public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public String getMovieName() {
	return movieName;
}

public void setMovieName(String movieName) {
	this.movieName = movieName;
}

public String getLanguage() {
	return language;
}

public void setLanguage(String language) {
	this.language = language;
}

public double getPrice() {
	return price;
}

public void setPrice(double price) {
	this.price = price;
}

public int getTotalSeats() {
	return totalSeats;
}

public void setTotalSeats(int totalSeats) {
	this.totalSeats = totalSeats;
}

public int getAvailableSeats() {
	return availableSeats;
}

public void setAvailableSeats(int availableSeats) {
	this.availableSeats = availableSeats;
}

}


