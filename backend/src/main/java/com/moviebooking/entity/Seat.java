package com.moviebooking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "seats")
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "showtime_id", nullable = false)
    private Showtime showtime;
    
    @Column(nullable = false)
    private String row;
    
    @Column(nullable = false)
    private Integer number;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeatType type;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeatStatus status;

    public enum SeatType {
        STANDARD, PREMIUM, VIP
    }

    public enum SeatStatus {
        AVAILABLE, TAKEN, SELECTED
    }

    public Seat() {}

    public Seat(Showtime showtime, String row, Integer number, SeatType type, SeatStatus status) {
        this.showtime = showtime;
        this.row = row;
        this.number = number;
        this.type = type;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Showtime getShowtime() { return showtime; }
    public void setShowtime(Showtime showtime) { this.showtime = showtime; }
    
    public String getRow() { return row; }
    public void setRow(String row) { this.row = row; }
    
    public Integer getNumber() { return number; }
    public void setNumber(Integer number) { this.number = number; }
    
    public SeatType getType() { return type; }
    public void setType(SeatType type) { this.type = type; }
    
    public SeatStatus getStatus() { return status; }
    public void setStatus(SeatStatus status) { this.status = status; }
}
