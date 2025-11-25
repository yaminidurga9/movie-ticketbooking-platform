package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class BookingController {

    private final EmailService emailService;

    @Autowired
    private BookingService bookingService;

    public BookingController(EmailService emailService) {
        this.emailService = emailService;
    }
    
    @PostMapping("/booking/confirm")
    public String confirmBooking(@RequestParam String movieName,
                                 @RequestParam String seatNumbers,
                                 @RequestParam String userEmail,
                                 @RequestParam int totalAmount,
                                 Model model) {

        List<String> selectedSeats = Arrays.asList(seatNumbers.split(","));
        Set<String> alreadyBooked = bookingService.getBookedSeats(movieName);

        // Prevent already booked seats
        for (String seat : selectedSeats) {
            if (alreadyBooked.contains(seat)) {
                model.addAttribute("movieName", movieName);
                model.addAttribute("email", userEmail);
                model.addAttribute("bookedSeats", alreadyBooked);
                model.addAttribute("seats", generateSeats());
                model.addAttribute("message", "❌ Seat " + seat + " is already booked! Please select another seat.");
                return "seats";
            }
        }

        // Save booking
        bookingService.bookSeats(movieName, selectedSeats);

        // ✅ Always send confirmation email
        String seatList = String.join(", ", selectedSeats);
        String subject = "🎟 Ticket Booking Confirmation - " + movieName;
        String message = "Dear User,\n\n"
                       + "Your ticket booking was successful!\n\n"
                       + "🎬 Movie: " + movieName + "\n"
                       + "💺 Seats: " + seatList + "\n"
                       + "💰 Total Paid: ₹" + totalAmount + "\n\n"
                       + "✅ Payment Successful!\n\n"
                       + "Enjoy your movie!\n\n"
                       + "Best regards,\nMovie Ticket Booking Team";

        emailService.sendEmail(userEmail, subject, message);

        // Show success page
        model.addAttribute("movieName", movieName);
        model.addAttribute("selectedSeats", seatList);
        model.addAttribute("email", userEmail);
        model.addAttribute("totalAmount", totalAmount);
        return "payment-success";
    }
    
    private List<String> generateSeats() {
        List<String> seats = new ArrayList<>();
        for (char row = 'A'; row <= 'L'; row++) {  // 12 rows: A–L
            for (int col = 1; col <= 9; col++) {  // 9 seats per row
                seats.add(row + String.valueOf(col));
            }
        }
        return seats;
    }


}