package com.moviebooking.service;

import com.moviebooking.entity.Booking;
import com.moviebooking.entity.Seat;
import com.moviebooking.entity.Showtime;
import com.moviebooking.entity.User;
import com.moviebooking.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private SeatService seatService;
    
    @Autowired
    private ShowtimeService showtimeService;
    
    public List<Booking> getBookingsByUser(Long userId) {
        return bookingRepository.findByUserId(userId);
    }
    
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }
    
    @Transactional
    public Booking createBooking(Long userId, Long showtimeId, List<Long> seatIds) {
        if (seatIds == null || seatIds.isEmpty()) {
            return null;
        }
        
        User user = new User();
        user.setId(userId);
        
        Showtime showtime = showtimeService.getShowtimeById(showtimeId);
        if (showtime == null) {
            return null;
        }
        
        List<Seat> seats = seatIds.stream()
                .map(seatService::getSeatById)
                .filter(seat -> seat != null && seat.getStatus() == Seat.SeatStatus.AVAILABLE)
                .toList();
        
        if (seats.size() != seatIds.size()) {
            return null;
        }
        
        double total = seats.stream()
                .mapToDouble(seat -> getPriceByType(seat.getType()))
                .sum();
        
        String qrCode = UUID.randomUUID().toString();
        
        Booking booking = new Booking(user, showtime, seats, total, qrCode);
        booking = bookingRepository.save(booking);
        
        seats.forEach(seat -> seatService.updateSeatStatus(seat.getId(), Seat.SeatStatus.TAKEN));
        
        return booking;
    }
    
    private double getPriceByType(Seat.SeatType type) {
        return switch (type) {
            case STANDARD -> 12.99;
            case PREMIUM -> 15.99;
            case VIP -> 19.99;
        };
    }
}
