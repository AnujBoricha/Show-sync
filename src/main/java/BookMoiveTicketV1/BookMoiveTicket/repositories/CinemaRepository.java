package BookMoiveTicketV1.BookMoiveTicket.repositories;


import BookMoiveTicketV1.BookMoiveTicket.entities.Cinema;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CinemaRepository extends JpaRepository<Cinema, Long> {
    List<Cinema> findByCity(String city);
}
