package com.moviebooking.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {
    
    @PostMapping("/process")
    public ResponseEntity<Map<String, Object>> processPayment(@RequestBody PaymentRequest request) {
        if (isValidCard(request.getCard())) {
            return ResponseEntity.ok(Map.of(
                "status", "success",
                "transactionId", "txn_" + System.currentTimeMillis(),
                "message", "Payment processed successfully"
            ));
        }
        
        return ResponseEntity.badRequest().body(Map.of(
            "status", "failed",
            "message", "Invalid card details"
        ));
    }
    
    private boolean isValidCard(Card card) {
        return card != null && 
               card.getNumber() != null && 
               card.getNumber().length() >= 13 &&
               card.getExpiry() != null &&
               card.getCvv() != null &&
               card.getCvv().length() == 3;
    }
    
    public static class PaymentRequest {
        private Long bookingId;
        private Card card;
        
        public Long getBookingId() { return bookingId; }
        public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
        
        public Card getCard() { return card; }
        public void setCard(Card card) { this.card = card; }
    }
    
    public static class Card {
        private String number;
        private String expiry;
        private String cvv;
        
        public String getNumber() { return number; }
        public void setNumber(String number) { this.number = number; }
        
        public String getExpiry() { return expiry; }
        public void setExpiry(String expiry) { this.expiry = expiry; }
        
        public String getCvv() { return cvv; }
        public void setCvv(String cvv) { this.cvv = cvv; }
    }
}
