package BookMoiveTicketV1.BookMoiveTicket.services;

import BookMoiveTicketV1.BookMoiveTicket.entities.Show;
import java.util.List;

public interface ShowService {

    Show addShow(Show show);
    List<Show> findShowbyMovie(Long movieId);
    List<Show> findShowbyHallId(Long hallId);
}
