package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
import java.util.*;

@Controller
public class MovieController {

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private BookingService bookingService; // ✅ shared seat data

    @GetMapping("/movies")
    public String showMovies(HttpSession session, Model model) {
        String email = (String) session.getAttribute("email");
        if (email == null) return "redirect:/login";

        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("Avengers: Endgame", "6:00 PM", "https://image.tmdb.org/t/p/w500/ulzhLuWrPK07P1YkdWQLZnQh1JL.jpg"));
        movies.add(new Movie("Inception", "9:00 PM", "https://m.media-amazon.com/images/I/51NbVEuw1HL._AC_.jpg"));
        movies.add(new Movie("Interstellar", "7:30 PM", "https://image.tmdb.org/t/p/w500/rAiYTfKGqDCRIIqo664sY9XZIvQ.jpg"));
        movies.add(new Movie("The Dark Knight", "8:00 PM", "https://image.tmdb.org/t/p/w500/qJ2tW6WMUDux911r6m7haRef0WH.jpg"));
        movies.add(new Movie("Avatar", "5:30 PM", "https://image.tmdb.org/t/p/w500/kyeqWdyUXW608qlYkRqosgbbJyK.jpg"));
        movies.add(new Movie("Joker", "10:00 PM", "https://image.tmdb.org/t/p/w500/udDclJoHjfjb8Ekgsd4FDteOkCU.jpg"));
        movies.add(new Movie("Titanic", "4:00 PM", "https://image.tmdb.org/t/p/w500/9xjZS2rlVxm8SFx8kPC3aIGCOYQ.jpg"));
        movies.add(new Movie("Spider-Man: No Way Home", "6:30 PM", "https://image.tmdb.org/t/p/w500/1g0dhYtq4irTY1GPXvft6k4YLjm.jpg"));
        movies.add(new Movie("Black Panther", "9:30 PM", "https://image.tmdb.org/t/p/w500/uxzzxijgPIY7slzFvMotPv8wjKA.jpg"));

        model.addAttribute("movies", movies);
        model.addAttribute("email", email);
        return "movies";
    }

    @GetMapping("/movies/select")
    public String selectMovie(@RequestParam("name") String name, HttpSession session, Model model) {
        String email = (String) session.getAttribute("email");
        if (email == null) return "redirect:/login";

        List<String> allSeats = generateSeats();
        Set<String> booked = bookingService.getBookedSeats(name); // ✅ shared data

        model.addAttribute("movieName", name);
        model.addAttribute("seats", allSeats);
        model.addAttribute("bookedSeats", booked);
        model.addAttribute("email", email);

        return "seats";
    }

    private List<String> generateSeats() {
        List<String> seats = new ArrayList<>();
        for (char row = 'A'; row <= 'L'; row++) {
            for (int num = 1; num <= 9; num++) {
                seats.add(row + String.valueOf(num));
            }
        }
        return seats;
    }
}
