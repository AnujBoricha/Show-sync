package BookMoiveTicketV1.BookMoiveTicket.services;

import BookMoiveTicketV1.BookMoiveTicket.entities.Movie;
import java.util.List;

public interface MovieService {
    Movie addMovie(Movie movie);
    List<Movie> getAllMovies();
    List<Movie> SerachMovieByLanguage(String language);
    List<Movie> SearchMovieByGenre(String genre);
    List<Movie> SearchMovieByTitle(String title);


}

