package com.moviebooking.service;

import com.moviebooking.entity.Seat;
import com.moviebooking.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeatService {
    
    @Autowired
    private SeatRepository seatRepository;
    
    public List<Seat> getSeatsByShowtime(Long showtimeId) {
        return seatRepository.findByShowtimeId(showtimeId);
    }
    
    public List<Seat> getAvailableSeats(Long showtimeId) {
        return seatRepository.findByShowtimeIdAndStatus(showtimeId, Seat.SeatStatus.AVAILABLE);
    }
    
    public Seat getSeatById(Long id) {
        return seatRepository.findById(id).orElse(null);
    }
    
    public Seat saveSeat(Seat seat) {
        return seatRepository.save(seat);
    }
    
    public void updateSeatStatus(Long seatId, Seat.SeatStatus status) {
        Seat seat = getSeatById(seatId);
        if (seat != null) {
            seat.setStatus(status);
            seatRepository.save(seat);
        }
    }
}
