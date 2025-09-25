package BookMoiveTicketV1.BookMoiveTicket.repositories;


import BookMoiveTicketV1.BookMoiveTicket.entities.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface ShowRepository extends JpaRepository<Show, Long> {
    List<Show> findByMovieId(Long movieId);
    List<Show> findByHallId(Long hallId);
}
