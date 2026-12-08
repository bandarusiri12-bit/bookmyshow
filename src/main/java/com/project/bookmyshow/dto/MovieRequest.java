package com.project.bookmyshow.dto;


// We use DTOs to receive and return data through REST APIs without exposing entity objects directly.
// record () inside components
// class {} inside fields

public record  MovieRequest(
	 
	String movieName,
	String language,
	double price,
	int totalSeats
	)

{}
