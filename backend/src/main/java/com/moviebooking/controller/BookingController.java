package com.moviebooking.controller;

import com.moviebooking.entity.Booking;
import com.moviebooking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {
    
    @Autowired
    private BookingService bookingService;
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createBooking(@RequestBody BookingRequest request) {
        Booking booking = bookingService.createBooking(
            request.getUserId(),
            request.getShowtimeId(),
            request.getSeats()
        );
        
        if (booking != null) {
            return ResponseEntity.ok(Map.of(
                "bookingId", booking.getId(),
                "status", booking.getStatus(),
                "total", booking.getTotal(),
                "qrCode", booking.getQrCode()
            ));
        }
        
        return ResponseEntity.badRequest().body(Map.of("message", "Booking failed - seats not available or invalid request"));
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<Map<String, Object>> getUserBookings(@PathVariable Long userId) {
        List<Booking> bookings = bookingService.getBookingsByUser(userId);
        return ResponseEntity.ok(Map.of("bookings", bookings));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long id) {
        Booking booking = bookingService.getBookingById(id);
        if (booking != null) {
            return ResponseEntity.ok(booking);
        }
        return ResponseEntity.notFound().build();
    }
    
    public static class BookingRequest {
        private Long userId;
        private Long showtimeId;
        private List<Long> seats;
        
        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        
        public Long getShowtimeId() { return showtimeId; }
        public void setShowtimeId(Long showtimeId) { this.showtimeId = showtimeId; }
        
        public List<Long> getSeats() { return seats; }
        public void setSeats(List<Long> seats) { this.seats = seats; }
    }
}
