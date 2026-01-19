# Quick Test Script for Movie Booking API
$baseUrl = "http://localhost:8080/api"

Write-Host "=== Quick API Test ===" -ForegroundColor Green

# Test 1: Get movies
try {
    $movies = Invoke-RestMethod -Uri "$baseUrl/movies" -Method "GET"
    Write-Host "✅ Movies API working - Found $($movies.movies.Count) movies" -ForegroundColor Green
    $movieId = $movies.movies[0].id
} catch {
    Write-Host "❌ Movies API failed: $($_.Exception.Message)" -ForegroundColor Red
    exit
}

# Test 2: Get showtimes
try {
    $showtimes = Invoke-RestMethod -Uri "$baseUrl/showtimes/movie/$movieId" -Method "GET"
    Write-Host "✅ Showtimes API working - Found $($showtimes.showtimes.Count) showtimes" -ForegroundColor Green
    $showtimeId = $showtimes.showtimes[0].id
} catch {
    Write-Host "❌ Showtimes API failed: $($_.Exception.Message)" -ForegroundColor Red
    exit
}

# Test 3: Get available seats
try {
    $seats = Invoke-RestMethod -Uri "$baseUrl/seats/showtime/$showtimeId/available" -Method "GET"
    Write-Host "✅ Seats API working - Found $($seats.seats.Count) available seats" -ForegroundColor Green
    if ($seats.seats.Count -ge 2) {
        $seatIds = @($seats.seats[0].id, $seats.seats[1].id)
    } else {
        Write-Host "⚠️ Not enough available seats for booking test" -ForegroundColor Yellow
        exit
    }
} catch {
    Write-Host "❌ Seats API failed: $($_.Exception.Message)" -ForegroundColor Red
    exit
}

# Test 4: Login
try {
    $loginBody = @{
        email = "john.doe@example.com"
        password = "password123"
    } | ConvertTo-Json -Depth 10
    
    $login = Invoke-RestMethod -Uri "$baseUrl/auth/login" -Method "POST" -ContentType "application/json" -Body $loginBody
    Write-Host "✅ Auth API working - User ID: $($login.userId)" -ForegroundColor Green
    $userId = $login.userId
} catch {
    Write-Host "❌ Auth API failed: $($_.Exception.Message)" -ForegroundColor Red
    exit
}

# Test 5: Create booking
try {
    $bookingBody = @{
        userId = $userId
        showtimeId = $showtimeId
        seats = $seatIds
    } | ConvertTo-Json -Depth 10
    
    $booking = Invoke-RestMethod -Uri "$baseUrl/bookings" -Method "POST" -ContentType "application/json" -Body $bookingBody
    Write-Host "✅ Booking API working - Booking ID: $($booking.bookingId), Total: $($booking.total)" -ForegroundColor Green
} catch {
    Write-Host "❌ Booking API failed: $($_.Exception.Message)" -ForegroundColor Red
    exit
}

Write-Host ""
Write-Host "🎉 All core APIs are working correctly!" -ForegroundColor Green
