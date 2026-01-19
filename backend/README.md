# Movie Booking API

A simple Spring Boot movie ticket booking application with SQLite database.

## Features

- Movie listing (Now Showing & Upcoming)
- Showtime management
- Interactive seat selection
- User authentication
- Booking management
- Payment processing (mock)

## API Endpoints

### Movies
- `GET /api/movies` - Get all movies
- `GET /api/movies/status/{status}` - Get movies by status (now_showing/upcoming)
- `GET /api/movies/{id}` - Get movie by ID
- `POST /api/movies` - Create new movie

### Showtimes
- `GET /api/showtimes/movie/{movieId}` - Get showtimes for a movie
- `GET /api/showtimes/movie/{movieId}/date?date=YYYY-MM-DDTHH:MM:SS` - Get showtimes by date
- `GET /api/showtimes/{id}` - Get showtime by ID
- `POST /api/showtimes` - Create new showtime

### Seats
- `GET /api/seats/showtime/{showtimeId}` - Get all seats for a showtime
- `GET /api/seats/showtime/{showtimeId}/available` - Get available seats
- `PUT /api/seats/{id}/status?status=AVAILABLE` - Update seat status

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - User login

### Bookings
- `POST /api/bookings` - Create new booking
- `GET /api/bookings/user/{userId}` - Get user bookings
- `GET /api/bookings/{id}` - Get booking by ID

### Payments
- `POST /api/payments/process` - Process payment

## Running the Application

1. Make sure you have Java 17+ and Maven installed
2. Navigate to the backend directory
3. Run: `mvn spring-boot:run`
4. The API will be available at `http://localhost:8080`

## Database

The application uses SQLite database (`movies.db`) which will be created automatically in the project root.

## Sample Data

The application automatically initializes with sample data including:
- 4 movies (2 now showing, 2 upcoming)
- 3 theaters
- Showtimes for now showing movies
- Complete seat layout for each showtime
- 2 sample users

## Sample API Calls

### Get Now Showing Movies
```bash
curl http://localhost:8080/api/movies/status/now_showing
```

### User Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"john.doe@example.com","password":"password123"}'
```

### Create Booking
```bash
curl -X POST http://localhost:8080/api/bookings \
  -H "Content-Type: application/json" \
  -d '{"userId":1,"showtimeId":1,"seats":[1,2]}'
```

### Process Payment
```bash
curl -X POST http://localhost:8080/api/payments/process \
  -H "Content-Type: application/json" \
  -d '{"bookingId":1,"card":{"number":"4111111111111111","expiry":"12/27","cvv":"123"}}'
```
