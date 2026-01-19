package com.moviebooking.service;

import com.moviebooking.entity.Showtime;
import com.moviebooking.repository.ShowtimeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ShowtimeService {
    
    @Autowired
    private ShowtimeRepository showtimeRepository;
    
    public List<Showtime> getShowtimesByMovie(Long movieId) {
        return showtimeRepository.findByMovieId(movieId);
    }
    
    public List<Showtime> getShowtimesByMovieAndDate(Long movieId, LocalDateTime date) {
        return showtimeRepository.findByMovieIdAndDate(movieId, date);
    }
    
    public Showtime getShowtimeById(Long id) {
        return showtimeRepository.findById(id).orElse(null);
    }
    
    public Showtime saveShowtime(Showtime showtime) {
        return showtimeRepository.save(showtime);
    }
}
