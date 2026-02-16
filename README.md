# DynamixNetworks_HotelReservationSystem
A Console Based Hotel Reservation system 
This project is a **console‑based Hotel Reservation System** written in **Java**.  
It is designed to manage hotel room bookings efficiently from the command line.

Users can:

- View available rooms  
- Book and cancel reservations  

Admins can:

- Manage rooms (add / remove / view)  
- View simple booking reports  

---

## Features

### 1. View Available Rooms
- Displays a list of all rooms that are currently **not booked**.
- Shows:
  - Room number  
  - Room type (Single / Double / Suite)  
  - Price per night  
  - Availability status  

### 2. Book a Room
- User selects a **room number** from the available rooms.
- Enters **customer details**:
  - Name  
  - Phone number  
- Enters **check‑in** and **check‑out** dates (YYYY‑MM‑DD).
- Creates a **reservation** and marks the room as **booked**.
- Each reservation gets a unique **Reservation ID**.

### 3. Cancel Reservation
- Lists all existing reservations.
- User enters a **Reservation ID** to cancel.
- The reservation is removed and the corresponding room is marked **available** again.

### 4. Customer Management
- **View all customers**:
  - Shows Customer ID, name, and phone number.
- **Update customer phone number**:
  - Choose a customer by ID and change their phone.

### 5. Admin Panel (Room Management)
- Protected by a simple **admin password** (`admin123`).
- Admin options:
  - **Add room**  
    - Enter room number, type, and price per night.  
  - **Remove room**  
    - Can only remove a room if it is **not currently booked**.  
  - **View all rooms**  
    - Shows all rooms with their details and availability status.

### 6. Booking Reports
- Shows a simple summary:
  - Total number of rooms
  - Number of available rooms
  - Number of booked rooms
  - Total number of reservations
- Also lists all **current reservations** with:
  - Reservation ID  
  - Room number  
  - Customer name  
  - Check‑in and check‑out dates
    

## Technologies Used

- **Language:** Java (compatible with Java 8 and above)  
- **Type:** Console‑based application (no GUI)  

