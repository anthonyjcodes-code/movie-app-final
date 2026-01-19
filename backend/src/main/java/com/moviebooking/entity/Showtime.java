package com.moviebooking.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "showtimes")
public class Showtime {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;
    
    @ManyToOne
    @JoinColumn(name = "theater_id", nullable = false)
    private Theater theater;
    
    @Column(nullable = false)
    private LocalDateTime time;
    
    private String format;
    
    @Column(nullable = false)
    private Double price;

    public Showtime() {}

    public Showtime(Movie movie, Theater theater, LocalDateTime time, String format, Double price) {
        this.movie = movie;
        this.theater = theater;
        this.time = time;
        this.format = format;
        this.price = price;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Movie getMovie() { return movie; }
    public void setMovie(Movie movie) { this.movie = movie; }
    
    public Theater getTheater() { return theater; }
    public void setTheater(Theater theater) { this.theater = theater; }
    
    public LocalDateTime getTime() { return time; }
    public void setTime(LocalDateTime time) { this.time = time; }
    
    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }
    
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
