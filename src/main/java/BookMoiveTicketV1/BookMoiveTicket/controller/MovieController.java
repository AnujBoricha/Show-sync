package BookMoiveTicketV1.BookMoiveTicket.controller;

import lombok.RequiredArgsConstructor;
import BookMoiveTicketV1.BookMoiveTicket.entities.Movie;
import BookMoiveTicketV1.BookMoiveTicket.services.MovieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {
    public final MovieService movieService;

    @PostMapping
    public ResponseEntity<Movie> addMovie(@RequestBody Movie movie){
        return ResponseEntity.ok(movieService.addMovie(movie));
    }

    @GetMapping
    public ResponseEntity<List<Movie>> findAllMovies(){
        return ResponseEntity.ok(movieService.getAllMovies());
    }

    @GetMapping("/search/language/{language}")
    public ResponseEntity<List<Movie>> getMoviesByLanguage(@PathVariable String language){
        return ResponseEntity.ok(movieService.SerachMovieByLanguage(language));

    }

    @GetMapping("/search/genre/{genre}")
    public ResponseEntity<List<Movie>> getMoviesByGenre(@PathVariable String genre){
        return ResponseEntity.ok(movieService.SearchMovieByGenre(genre));
    }

    @GetMapping("/search/title/{title}")
    public ResponseEntity<List<Movie>> getMoviesByTitle(@PathVariable String title){
        return ResponseEntity.ok(movieService.SearchMovieByTitle(title));
    }



}
