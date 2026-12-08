package com.project.bookmyshow.service;

// Movie Service handles movie related business logic

import java.util.List;
import org.springframework.stereotype.Service;
import com.project.bookmyshow.entity.Movie;
import com.project.bookmyshow.repository.MovieRepository;

@Service

public class MovieService {

	private final MovieRepository movieRepository;
	public MovieService(MovieRepository movieRepository) {
		this.movieRepository=movieRepository;
	}
		public Movie addMovie (Movie movie) {
			movie.setAvailableSeats(movie.getTotalSeats());
			return movieRepository.save(movie);
			
		}
		
		public List<Movie> getAllMovies(){
			return movieRepository.findAll();
		}
		
		public Movie getMovieById (Long Id) {
			return movieRepository.findById(Id).orElseThrow (()-> new RuntimeException("Movie not found"));
		
	}
		
		public Movie updateMovie(Long id ,Movie updatedMovie ) {
			Movie movie =getMovieById(id);
			movie.setMovieName(updatedMovie.getMovieName());
			movie.setLanguage(updatedMovie.getLanguage());
			movie.setPrice(updatedMovie.getPrice());
			return movieRepository.save(movie);
		}
	
		public void deleteMovie(Long id) {
			
			Movie movie=getMovieById(id);
			movieRepository.delete(movie);
		}
}
