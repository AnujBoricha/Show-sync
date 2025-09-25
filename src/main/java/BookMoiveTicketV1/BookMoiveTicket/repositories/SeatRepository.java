package BookMoiveTicketV1.BookMoiveTicket.repositories;


import BookMoiveTicketV1.BookMoiveTicket.entities.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByHallId(Long hallId);
}

