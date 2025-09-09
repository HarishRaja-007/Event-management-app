Event Management Console App

A simple Java console-based Event Management System that allows users to create events, sell/allocate tickets, handle RSVPs, process attendee check-ins, and generate attendee lists & revenue reports. The project demonstrates core OOP concepts like inheritance, polymorphism, method overloading/overriding, and encapsulation.

🚀 Features

Create and manage multiple events (name, date, venue, capacity).

Register attendees and capture RSVPs.

Sell and allocate tickets (Regular / VIP).

Support ticket pricing and badge printing by ticket type.

Attendee check-in with status validation.

Generate event-wise attendee lists.

Compute revenue per event and per ticket type.

🛠️ OOP Concepts Implemented

Inheritance → VIPTicket and RegularTicket extend Ticket.

Method Overloading → rsvp() works with either attendeeId or name+email.

Method Overriding → price() and printBadge() differ for ticket types.

Polymorphism → Store all tickets as Ticket and compute total revenue dynamically.

Encapsulation → Ticket states and check-in flow are controlled by proper access methods.

📂 Project Structure
src/
 ├── Event.java          # Event details  
 ├── Attendee.java       # Attendee info & RSVP handling  
 ├── Ticket.java         # Base Ticket class  
 ├── RegularTicket.java  # Inherits Ticket  
 ├── VIPTicket.java      # Inherits Ticket  
 ├── EventService.java   # Core business logic (ticketing, RSVP, reports)  
 ├── EventAppMain.java   # Main runner class for testing  
