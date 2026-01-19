# Movie Booking API Documentation

## Base URL
```
http://localhost:8080/api
```

---

## Movies API

### Get All Movies
**GET** `/movies`

**Response:**
```json
{
  "movies": [
    {
      "id": 1,
      "title": "Inception",
      "poster": "https://example.com/inception.jpg",
      "duration": 148,
      "rating": "PG-13",
      "genres": ["Action", "Sci-Fi", "Thriller"],
      "releaseDate": "2024-01-15",
      "status": "NOW_SHOWING"
    }
  ]
}
```

### Get Movies by Status
**GET** `/movies/status/{status}`

**Path Parameters:**
- `status`: `now_showing` or `upcoming`

**Response:**
```json
{
  "movies": [
    {
      "id": 1,
      "title": "Inception",
      "poster": "https://example.com/inception.jpg",
      "duration": 148,
      "rating": "PG-13",
      "genres": ["Action", "Sci-Fi", "Thriller"],
      "releaseDate": "2024-01-15",
      "status": "NOW_SHOWING"
    }
  ]
}
```

### Get Movie by ID
**GET** `/movies/{id}`

**Path Parameters:**
- `id`: Movie ID

**Response:**
```json
{
  "id": 1,
  "title": "Inception",
  "poster": "https://example.com/inception.jpg",
  "duration": 148,
  "rating": "PG-13",
  "genres": ["Action", "Sci-Fi", "Thriller"],
  "releaseDate": "2024-01-15",
  "status": "NOW_SHOWING"
}
```

### Create Movie
**POST** `/movies`

**Request Body:**
```json
{
  "title": "New Movie",
  "poster": "https://example.com/poster.jpg",
  "duration": 120,
  "rating": "PG-13",
  "genres": ["Action", "Drama"],
  "releaseDate": "2024-02-01",
  "status": "UPCOMING"
}
```

**Response:**
```json
{
  "id": 5,
  "title": "New Movie",
  "poster": "https://example.com/poster.jpg",
  "duration": 120,
  "rating": "PG-13",
  "genres": ["Action", "Drama"],
  "releaseDate": "2024-02-01",
  "status": "UPCOMING"
}
```

---

## Showtimes API

### Get Showtimes by Movie
**GET** `/showtimes/movie/{movieId}`

**Path Parameters:**
- `movieId`: Movie ID

**Response:**
```json
{
  "showtimes": [
    {
      "id": 1,
      "movie": {
        "id": 1,
        "title": "Inception",
        "poster": "https://example.com/inception.jpg",
        "duration": 148,
        "rating": "PG-13",
        "genres": ["Action", "Sci-Fi", "Thriller"],
        "releaseDate": "2024-01-15",
        "status": "NOW_SHOWING"
      },
      "theater": {
        "id": 1,
        "name": "Cineplex Downtown",
        "location": "123 Main St, City Center",
        "totalRows": 8,
        "seatsPerRow": 12
      },
      "time": "2026-01-19T22:12:33.615",
      "format": "2D",
      "price": 12.99
    }
  ]
}
```

### Get Showtimes by Movie and Date
**GET** `/showtimes/movie/{movieId}/date?date={date}`

**Path Parameters:**
- `movieId`: Movie ID

**Query Parameters:**
- `date`: Date in ISO format (YYYY-MM-DDTHH:MM:SS)

**Response:**
```json
{
  "showtimes": [
    {
      "id": 1,
      "movie": {
        "id": 1,
        "title": "Inception"
      },
      "theater": {
        "id": 1,
        "name": "Cineplex Downtown"
      },
      "time": "2026-01-19T22:12:33.615",
      "format": "2D",
      "price": 12.99
    }
  ]
}
```

### Get Showtime by ID
**GET** `/showtimes/{id}`

**Path Parameters:**
- `id`: Showtime ID

**Response:**
```json
{
  "id": 1,
  "movie": {
    "id": 1,
    "title": "Inception"
  },
  "theater": {
    "id": 1,
    "name": "Cineplex Downtown"
  },
  "time": "2026-01-19T22:12:33.615",
  "format": "2D",
  "price": 12.99
}
```

### Create Showtime
**POST** `/showtimes`

**Request Body:**
```json
{
  "movie": {
    "id": 1
  },
  "theater": {
    "id": 1
  },
  "time": "2026-01-20T18:30:00",
  "format": "2D",
  "price": 12.99
}
```

---

## Seats API

### Get All Seats for Showtime
**GET** `/seats/showtime/{showtimeId}`

**Path Parameters:**
- `showtimeId`: Showtime ID

**Response:**
```json
{
  "seats": [
    {
      "id": 1,
      "showtime": {
        "id": 1,
        "movie": {
          "id": 1,
          "title": "Inception"
        },
        "theater": {
          "id": 1,
          "name": "Cineplex Downtown"
        }
      },
      "row": "A",
      "number": 1,
      "type": "VIP",
      "status": "AVAILABLE"
    }
  ],
  "price": {
    "standard": 12.99,
    "premium": 15.99,
    "vip": 19.99
  }
}
```

### Get Available Seats for Showtime
**GET** `/seats/showtime/{showtimeId}/available`

**Path Parameters:**
- `showtimeId`: Showtime ID

**Response:**
```json
{
  "seats": [
    {
      "id": 1,
      "showtime": {
        "id": 1
      },
      "row": "A",
      "number": 1,
      "type": "VIP",
      "status": "AVAILABLE"
    }
  ]
}
```

### Get Seat by ID
**GET** `/seats/{id}`

**Path Parameters:**
- `id`: Seat ID

**Response:**
```json
{
  "id": 1,
  "showtime": {
    "id": 1
  },
  "row": "A",
  "number": 1,
  "type": "VIP",
  "status": "AVAILABLE"
}
```

### Update Seat Status
**PUT** `/seats/{id}/status?status={status}`

**Path Parameters:**
- `id`: Seat ID

**Query Parameters:**
- `status`: `AVAILABLE`, `TAKEN`, or `SELECTED`

---

## Authentication API

### Register User
**POST** `/auth/register`

**Request Body:**
```json
{
  "email": "user@example.com",
  "password": "password123",
  "name": "John Doe"
}
```

**Response:**
```json
{
  "userId": 3,
  "email": "user@example.com",
  "name": "John Doe",
  "message": "Registration successful"
}
```

### User Login
**POST** `/auth/login`

**Request Body:**
```json
{
  "email": "user@example.com",
  "password": "password123"
}
```

**Response:**
```json
{
  "userId": 1,
  "email": "user@example.com",
  "name": "John Doe",
  "token": "simple-jwt-token-1"
}
```

---

## Bookings API

### Create Booking
**POST** `/bookings`

**Request Body:**
```json
{
  "userId": 1,
  "showtimeId": 1,
  "seats": [1, 2]
}
```

**Response:**
```json
{
  "bookingId": 3,
  "status": "CONFIRMED",
  "total": 39.98,
  "qrCode": "abc123-def456-ghi789"
}
```

### Get User Bookings
**GET** `/bookings/user/{userId}`

**Path Parameters:**
- `userId`: User ID

**Response:**
```json
{
  "bookings": [
    {
      "id": 3,
      "user": {
        "id": 1,
        "email": "user@example.com",
        "name": "John Doe"
      },
      "showtime": {
        "id": 1,
        "movie": {
          "id": 1,
          "title": "Inception"
        },
        "theater": {
          "id": 1,
          "name": "Cineplex Downtown"
        },
        "time": "2026-01-19T22:12:33.615",
        "format": "2D",
        "price": 12.99
      },
      "seats": [
        {
          "id": 1,
          "row": "A",
          "number": 1,
          "type": "VIP",
          "status": "TAKEN"
        }
      ],
      "total": 39.98,
      "bookingTime": "2026-01-19T14:30:00",
      "qrCode": "abc123-def456-ghi789",
      "status": "CONFIRMED"
    }
  ]
}
```

### Get Booking by ID
**GET** `/bookings/{id}`

**Path Parameters:**
- `id`: Booking ID

**Response:**
```json
{
  "id": 3,
  "user": {
    "id": 1,
    "email": "user@example.com",
    "name": "John Doe"
  },
  "showtime": {
    "id": 1,
    "movie": {
      "id": 1,
      "title": "Inception"
    },
    "theater": {
      "id": 1,
      "name": "Cineplex Downtown"
    },
    "time": "2026-01-19T22:12:33.615",
    "format": "2D",
    "price": 12.99
  },
  "seats": [
    {
      "id": 1,
      "row": "A",
      "number": 1,
      "type": "VIP",
      "status": "TAKEN"
    }
  ],
  "total": 39.98,
  "bookingTime": "2026-01-19T14:30:00",
  "qrCode": "abc123-def456-ghi789",
  "status": "CONFIRMED"
}
```

---

## Payment API

### Process Payment
**POST** `/payments/process`

**Request Body:**
```json
{
  "bookingId": 3,
  "card": {
    "number": "4111111111111111",
    "expiry": "12/27",
    "cvv": "123"
  }
}
```

**Response:**
```json
{
  "status": "success",
  "transactionId": "txn_1768834096141",
  "message": "Payment processed successfully"
}
```

---

## Error Responses

### 400 Bad Request
```json
{
  "message": "Booking failed - seats not available or invalid request"
}
```

### 404 Not Found
```json
{
  "timestamp": "2026-01-19T14:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "No message available",
  "path": "/api/movies/99999"
}
```

### 500 Internal Server Error
```json
{
  "timestamp": "2026-01-19T14:30:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "Error details",
  "path": "/api/bookings"
}
```

---

## Data Types

### Movie Status
- `NOW_SHOWING`
- `UPCOMING`

### Seat Type
- `STANDARD` - $12.99
- `PREMIUM` - $15.99
- `VIP` - $19.99

### Seat Status
- `AVAILABLE`
- `TAKEN`
- `SELECTED`

### Booking Status
- `PENDING`
- `CONFIRMED`
- `CANCELLED`

---

## Sample Test Data

### Default Users
- Email: `john.doe@example.com`, Password: `password123`
- Email: `jane.smith@example.com`, Password: `password456`

### Default Movies
- Inception (NOW_SHOWING)
- The Dark Knight (NOW_SHOWING)
- Interstellar (UPCOMING)
- The Matrix (UPCOMING)

### Default Theaters
- Cineplex Downtown (8 rows, 12 seats per row)
- MegaPlex Mall (10 rows, 14 seats per row)
- Classic Cinema (6 rows, 10 seats per row)