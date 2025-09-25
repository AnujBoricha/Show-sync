package BookMoiveTicketV1.BookMoiveTicket.repositories;


import BookMoiveTicketV1.BookMoiveTicket.entities.Hall;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
//
//public interface MovieRepository extends JpaRepository<Movie, Long> {
//    List<Movie> findByLanguage(String language);
//    List<Movie> findByGenre(String genre);
//    List<Movie> findByTitleContainingIgnoreCase(String title);
//}
//
//public interface CinemaRepository extends JpaRepository<Cinema, Long> {
//    List<Cinema> findByCity(String city);
//}

public interface HallRepository extends JpaRepository<Hall, Long> {
    List<Hall> findByCinemaId(Long cinemaId);
}