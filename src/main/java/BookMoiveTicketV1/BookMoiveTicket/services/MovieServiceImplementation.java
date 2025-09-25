package BookMoiveTicketV1.BookMoiveTicket.services;

import BookMoiveTicketV1.BookMoiveTicket.entities.Movie;
import BookMoiveTicketV1.BookMoiveTicket.repositories.MovieRepository;
import BookMoiveTicketV1.BookMoiveTicket.services.MovieService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MovieServiceImplementation implements  MovieService {

    private final MovieRepository movieRepository;

//    @Override
    public Movie addMovie(Movie movie){
        return movieRepository.save(movie);
    }

//    @Override
    public List<Movie> getAllMovies(){
        return movieRepository.findAll();
    }

//    @Override
    public List<Movie>SerachMovieByLanguage(String language){
        return movieRepository.findByLanguage(language);
    }

//    @Override
    public List<Movie>SearchMovieByGenre(String genre){
        return movieRepository.findByGenre(genre);
    }

//    @Override
    public List<Movie>SearchMovieByTitle(String title){
        return movieRepository.findByTitleContainingIgnoreCase(title);

    }

}
