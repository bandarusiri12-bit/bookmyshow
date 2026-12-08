package com.project.bookmyshow.controller;


import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.project.bookmyshow.entity.Movie;
import com.project.bookmyshow.service.MovieService;


@RestController //  it handles the http request
@RequestMapping // it defines the url path


public class MovieController {

	private final MovieService movieService;
	public MovieController(MovieService movieService) {
		this.movieService=movieService;
	}
	
@PostMapping // to create or add data

public Movie addMovie(@RequestBody Movie movie) { 
	return movieService.addMovie(movie);
	
}
	@GetMapping // to retreive data
	
	public List<Movie> getAllMovies(){
		return movieService.getAllMovies();
	}
	
	@GetMapping("/{id}")																																																																																																																																																																																																																																																																																																																																																																																																																																																																																							
	
	public Movie getMovieById(@PathVariable Long id) {
		
		return movieService.getMovieById(id);
		
	}
	
	@PutMapping("/{id}") //it handles the update request
	
	public Movie updateMovie(@PathVariable Long id,@RequestBody Movie movie) {
		
		return movieService.updateMovie(id, movie);
	}
	
	@DeleteMapping("/{id}")
	
	public String deleteMovie(@PathVariable Long id) {
		
		movieService.deleteMovie(id);
		return "movie deleted successfully";
	}
	
}
