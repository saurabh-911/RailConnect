# 🚆 Train Reservation System

Building a train reservation backend system from scratch using **Spring Boot + MySQL**.

The goal is to start with a minimal working system and gradually evolve it towards a more realistic IRCTC-like design.

---

## 🎯 Objective

To understand how real-world booking systems work by:
- designing entities from scratch
- handling seat allocation
- managing data consistency
- evolving the system step by step

---

## ⚙️ Tech Stack

- Spring Boot  
- MySQL
- React (later)

---

## 🚀 Current Scope (Phase 1)

Starting with a simplified version:

- Basic train search & booking
- Entity modeling (User, Train, Station, etc.)
- Seat allocation (fixed 1–100 per train)
- REST APIs for booking flow

> Keeping constraints simple initially to focus on correctness and design.

---

## 🧩 Core Design

The system is modeled around real-world entities:

- **User** → books tickets  
- **Station** → identified by codes  
- **Train** → connects stations  
- **Schedule** → defines train availability  
- **Route** → ordered list of stations  
- **Seat** → currently 1–100 per train  
- **Ticket** → booking record  
- **Payment** → linked with ticket  

---

## 🔄 Booking Flow

1. Search trains between stations  
2. Select train and date  
3. Check seat availability  
4. Book ticket  
5. Allocate seat  

---

## 📈 Planned Enhancements

Once the base system is stable:

### Booking Logic
- Waiting list
- RAC (Reservation Against Cancellation)
- Seat allocation strategies

### System Design Challenges
- Concurrent bookings
- Transaction handling & consistency

### Features
- Ticket PDF generation  
- Notifications (SMS/Email)  
- Booking status tracking  

---

## 📌 Approach

- Build incrementally  
- Focus on clear design decisions  
- Improve system with each iteration  

---

## 📅 Progress

This project is being developed step by step with continuous improvements over time.

---

## 🤝 Feedback

Suggestions or improvements are always welcome.
