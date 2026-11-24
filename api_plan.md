## 1. APIs

### 1.1 HotelManager (Admin)

#### Hotel Management

| Method             | Endpoint                         |
| ------------------ | -------------------------------- |
| POST, GET          | `/api/v1/admin/hotels`           |
| GET, PATCH, DELETE | `/api/v1/admin/hotels/{hotelId}` |

#### Room Management

| Method             | Endpoint                                        |
| ------------------ | ----------------------------------------------- |
| POST, GET          | `/api/v1/admin/hotels/{hotelId}/rooms`          |
| GET, PATCH, DELETE | `/api/v1/admin/hotels/{hotelId}/rooms/{roomId}` |

#### Booking Management

| Method | Endpoint                 | Query Parameters                            |
| ------ | ------------------------ | ------------------------------------------- |
| GET    | `/api/v1/admin/bookings` | `hotelId`, `startDate`, `endDate`, `status` |

#### Reports

| Method | Endpoint                | Query Parameters       |
| ------ | ----------------------- | ---------------------- |
| POST   | `/api/v1/admin/reports` | `startDate`, `endDate` |

#### Inventory Management

| Method | Endpoint                                             |
| ------ | ---------------------------------------------------- |
| PATCH  | `/api/v1/admins/inventory/{hotelId}/{roomId}/{date}` |

---

### 1.2 Guest

#### Hotel Search and Details

| Method | Endpoint                                  | Query Parameters / Notes                                                    |
| ------ | ----------------------------------------- | --------------------------------------------------------------------------- |
| GET    | `/api/v1/hotels/search`                   | `city`, `checkinDate`, `checkoutDate`, `numberOfRooms` (Paginated Response) |
| GET    | `/api/v1/hotels/{hotelId}`                | `checkinDate`, `checkoutDate`, `numberOfRooms`                              |
| GET    | `/api/v1/hotels/{hotelId}/rooms/{roomId}` | -                                                                           |

#### Booking Creation

| Method | Endpoint                       | Request Body / Notes                |
| ------ | ------------------------------ | ----------------------------------- |
| POST   | `/api/v1/bookings`             | -                                   |
| POST   | `/api/v1/guests`               | -                                   |
| PATCH  | `/api/v1/bookings`             | Array of `guestId`, `paymentMethod` |
| POST   | `/api/v1/payments/{bookingId}` | -                                   |

#### Booking Retrieval and Cancellation

| Method | Endpoint                       |
| ------ | ------------------------------ |
| GET    | `/api/v1/bookings`             |
| GET    | `/api/v1/bookings/{bookingId}` |
| PATCH  | `/api/v1/bookings/cancel`      |

---

### 1.3 User

#### Authentication

| Method | Endpoint              |
| ------ | --------------------- |
| POST   | `/api/v1/auth/login`  |
| POST   | `/api/v1/auth/signup` |
| POST   | `/api/v1/auth/verify` |

---

### 1.4 System

#### Automated Booking Reset

| Method | Endpoint                         | Description                     |
| ------ | -------------------------------- | ------------------------------- |
| PATCH  | `/api/v1/bookings/resetBookings` | Cron Job running every 1 minute |

---
