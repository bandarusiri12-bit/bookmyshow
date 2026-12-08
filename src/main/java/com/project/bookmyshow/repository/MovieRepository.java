package com.project.bookmyshow.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.bookmyshow.entity.Movie;


//JpaRepository means provides ready made database methods ,we do not need to write these methods ourselves
//it helps us to perform CRUD operations easily

public interface MovieRepository extends JpaRepository<Movie, Long>{ // here Movie means which entity we are working with Long =ID TYPE
	  

}
