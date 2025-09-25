package BookMoiveTicketV1.BookMoiveTicket.services;
import BookMoiveTicketV1.BookMoiveTicket.entities.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface seatRepository extends JpaRepository<Seat,Long>{
    List<Seat> findSeatByHallId(Long hallId);
}
