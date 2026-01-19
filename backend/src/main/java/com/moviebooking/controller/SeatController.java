package com.moviebooking.controller;

import com.moviebooking.entity.Seat;
import com.moviebooking.service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/seats")
@CrossOrigin(origins = "*")
public class SeatController {
    
    @Autowired
    private SeatService seatService;
    
    @GetMapping("/showtime/{showtimeId}")
    public ResponseEntity<Map<String, Object>> getSeatsByShowtime(@PathVariable Long showtimeId) {
        List<Seat> seats = seatService.getSeatsByShowtime(showtimeId);
        Map<String, Object> response = Map.of(
            "seats", seats,
            "price", Map.of(
                "standard", 12.99,
                "premium", 15.99,
                "vip", 19.99
            )
        );
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/showtime/{showtimeId}/available")
    public ResponseEntity<Map<String, Object>> getAvailableSeats(@PathVariable Long showtimeId) {
        List<Seat> seats = seatService.getAvailableSeats(showtimeId);
        return ResponseEntity.ok(Map.of("seats", seats));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Seat> getSeatById(@PathVariable Long id) {
        Seat seat = seatService.getSeatById(id);
        if (seat != null) {
            return ResponseEntity.ok(seat);
        }
        return ResponseEntity.notFound().build();
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<Void> updateSeatStatus(
            @PathVariable Long id,
            @RequestParam Seat.SeatStatus status) {
        seatService.updateSeatStatus(id, status);
        return ResponseEntity.ok().build();
    }
}
