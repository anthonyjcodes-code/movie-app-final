package com.moviebooking.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "movies")
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    private String poster;
    
    @Column(name = "duration_minutes")
    private Integer duration;
    
    private String rating;
    
    @ElementCollection
    @CollectionTable(name = "movie_genres", joinColumns = @JoinColumn(name = "movie_id"))
    @Column(name = "genre")
    private List<String> genres;
    
    @Column(name = "release_date")
    private LocalDate releaseDate;
    
    @Enumerated(EnumType.STRING)
    private MovieStatus status;
    
    public enum MovieStatus {
        NOW_SHOWING, UPCOMING
    }

    public Movie() {}

    public Movie(String title, String poster, Integer duration, String rating, 
                 List<String> genres, LocalDate releaseDate, MovieStatus status) {
        this.title = title;
        this.poster = poster;
        this.duration = duration;
        this.rating = rating;
        this.genres = genres;
        this.releaseDate = releaseDate;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getPoster() { return poster; }
    public void setPoster(String poster) { this.poster = poster; }
    
    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
    
    public String getRating() { return rating; }
    public void setRating(String rating) { this.rating = rating; }
    
    public List<String> getGenres() { return genres; }
    public void setGenres(List<String> genres) { this.genres = genres; }
    
    public LocalDate getReleaseDate() { return releaseDate; }
    public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }
    
    public MovieStatus getStatus() { return status; }
    public void setStatus(MovieStatus status) { this.status = status; }
}
