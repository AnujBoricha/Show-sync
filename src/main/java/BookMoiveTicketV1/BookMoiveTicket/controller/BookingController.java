package BookMoiveTicketV1.BookMoiveTicket.controller;
import lombok.RequiredArgsConstructor;
import BookMoiveTicketV1.BookMoiveTicket.entities.Booking;
import BookMoiveTicketV1.BookMoiveTicket.services.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("api/bookings")
@RequiredArgsConstructor

public class BookingController {

    private final BookingService bookingService;
    public ResponseEntity<Booking> bookSeats(
            @PathVariable Long showId,
            @RequestParam String userId,
            @RequestBody List<Long> seatIds) {
        return ResponseEntity.ok(bookingService.bookSeats(showId, seatIds, userId));
    }
}
