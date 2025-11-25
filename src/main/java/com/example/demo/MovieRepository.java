package com.example.demo;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class MovieRepository {

    private final List<Movie> movies = new ArrayList<>();

    public MovieRepository() {
    	movies.add(new Movie("Avengers: Endgame", "6:00 PM", "https://image.tmdb.org/t/p/w500/ulzhLuWrPK07P1YkdWQLZnQh1JL.jpg"));
    	movies.add(new Movie("Inception", "9:00 PM", "https://m.media-amazon.com/images/I/51NbVEuw1HL._AC_.jpg"));
    	movies.add(new Movie("Interstellar", "7:30 PM", "https://image.tmdb.org/t/p/w500/rAiYTfKGqDCRIIqo664sY9XZIvQ.jpg"));
    	movies.add(new Movie("The Dark Knight", "8:00 PM", "https://image.tmdb.org/t/p/w500/qJ2tW6WMUDux911r6m7haRef0WH.jpg"));
    	movies.add(new Movie("Avatar", "5:30 PM", "https://image.tmdb.org/t/p/w500/kyeqWdyUXW608qlYkRqosgbbJyK.jpg"));
    	movies.add(new Movie("Joker", "10:00 PM", "https://image.tmdb.org/t/p/w500/udDclJoHjfjb8Ekgsd4FDteOkCU.jpg"));
    	movies.add(new Movie("Titanic", "4:00 PM", "https://image.tmdb.org/t/p/w500/9xjZS2rlVxm8SFx8kPC3aIGCOYQ.jpg"));
    	movies.add(new Movie("Spider-Man: No Way Home", "6:30 PM", "https://image.tmdb.org/t/p/w500/1g0dhYtq4irTY1GPXvft6k4YLjm.jpg"));
    	movies.add(new Movie("Black Panther", "9:30 PM", "https://image.tmdb.org/t/p/w500/uxzzxijgPIY7slzFvMotPv8wjKA.jpg"));

  
    }

    public List<Movie> findAll() {
        return movies;
    }

    public Movie findByName(String name) {
        return movies.stream()
                .filter(m -> m.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
}
