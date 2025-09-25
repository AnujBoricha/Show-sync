package BookMoiveTicketV1.BookMoiveTicket.services;
import  BookMoiveTicketV1.BookMoiveTicket.entities.Booking;
import java.util.List;


public interface BookingService {
    Booking bookSeats(Long ShowId, List<Long> seatIds, String userId);
}
