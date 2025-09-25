package BookMoiveTicketV1.BookMoiveTicket.services;

import BookMoiveTicketV1.BookMoiveTicket.entities.Show;
import BookMoiveTicketV1.BookMoiveTicket.repositories.ShowRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ShowServiceImplementation implements ShowService {

    private ShowRepository showRepository;

    public Show addShow(Show show){
        return showRepository.save(show);
    }

    public List<Show>findShowbyMovie(Long ShowId){
        return showRepository.findByMovieId(ShowId);
    }
    public List<Show>findShowbyHallId(Long HallId){
        return showRepository.findByHallId(HallId);
    }

}
