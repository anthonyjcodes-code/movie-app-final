package com.moviebooking.config;

import com.moviebooking.entity.*;
import com.moviebooking.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private MovieRepository movieRepository;
    
    @Autowired
    private TheaterRepository theaterRepository;
    
    @Autowired
    private ShowtimeRepository showtimeRepository;
    
    @Autowired
    private SeatRepository seatRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Override
    public void run(String... args) throws Exception {
        initializeMovies();
        initializeTheaters();
        initializeShowtimes();
        initializeSeats();
        initializeUsers();
    }
    
    private void initializeMovies() {
        List<Movie> movies = Arrays.asList(
            new Movie("Inception", "https://example.com/inception.jpg", 148, "PG-13", 
                     Arrays.asList("Action", "Sci-Fi", "Thriller"), 
                     LocalDate.of(2024, 1, 15), Movie.MovieStatus.NOW_SHOWING),
            new Movie("The Dark Knight", "https://example.com/darkknight.jpg", 152, "PG-13", 
                     Arrays.asList("Action", "Crime", "Drama"), 
                     LocalDate.of(2024, 1, 20), Movie.MovieStatus.NOW_SHOWING),
            new Movie("Interstellar", "https://example.com/interstellar.jpg", 169, "PG-13", 
                     Arrays.asList("Adventure", "Drama", "Sci-Fi"), 
                     LocalDate.of(2024, 2, 1), Movie.MovieStatus.UPCOMING),
            new Movie("The Matrix", "https://example.com/matrix.jpg", 136, "R", 
                     Arrays.asList("Action", "Sci-Fi"), 
                     LocalDate.of(2024, 2, 15), Movie.MovieStatus.UPCOMING)
        );
        
        movieRepository.saveAll(movies);
    }
    
    private void initializeTheaters() {
        List<Theater> theaters = Arrays.asList(
            new Theater("Cineplex Downtown", "123 Main St, City Center", 8, 12),
            new Theater("MegaPlex Mall", "456 Shopping Ave, Westside", 10, 14),
            new Theater("Classic Cinema", "789 Old Town Rd, Historic District", 6, 10)
        );
        
        theaterRepository.saveAll(theaters);
    }
    
    private void initializeShowtimes() {
        List<Movie> movies = movieRepository.findAll();
        List<Theater> theaters = theaterRepository.findAll();
        
        if (!movies.isEmpty() && !theaters.isEmpty()) {
            LocalDateTime now = LocalDateTime.now();
            
            for (int i = 0; i < 2 && i < movies.size(); i++) {
                Movie movie = movies.get(i);
                Theater theater = theaters.get(0);
                
                for (int j = 0; j < 3; j++) {
                    Showtime showtime = new Showtime(
                        movie, 
                        theater, 
                        now.plusHours(j * 3 + 2), 
                        "2D", 
                        12.99
                    );
                    showtimeRepository.save(showtime);
                }
            }
        }
    }
    
    private void initializeSeats() {
        List<Showtime> showtimes = showtimeRepository.findAll();
        
        for (Showtime showtime : showtimes) {
            for (char row = 'A'; row <= 'H'; row++) {
                for (int num = 1; num <= 12; num++) {
                    Seat.SeatType type = Seat.SeatType.STANDARD;
                    if (row <= 'C') type = Seat.SeatType.VIP;
                    else if (row <= 'E') type = Seat.SeatType.PREMIUM;
                    
                    Seat seat = new Seat(
                        showtime,
                        String.valueOf(row),
                        num,
                        type,
                        Seat.SeatStatus.AVAILABLE
                    );
                    seatRepository.save(seat);
                }
            }
        }
    }
    
    private void initializeUsers() {
        List<User> users = Arrays.asList(
            new User("john.doe@example.com", "password123", "John Doe"),
            new User("jane.smith@example.com", "password456", "Jane Smith")
        );
        
        userRepository.saveAll(users);
    }
}
