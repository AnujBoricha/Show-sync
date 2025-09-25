package BookMoiveTicketV1.BookMoiveTicket.controller;

import lombok.RequiredArgsConstructor;
import BookMoiveTicketV1.BookMoiveTicket.entities.Show;
import BookMoiveTicketV1.BookMoiveTicket.services.ShowService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/show")
@RequiredArgsConstructor
public class ShowController {

    public ShowService showService;

    @PostMapping
    public ResponseEntity<Show> addShow(@RequestBody Show show){
        return ResponseEntity.ok(showService.addShow(show));
    }

    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<Show>> getShowByMovieId(@PathVariable Long movieId){
        return ResponseEntity.ok(showService.findShowbyMovie(movieId));
    }

    @GetMapping("/hall/{hallId}")
    public ResponseEntity<List<Show>> getShowByHallId(@PathVariable Long hallId){
        return ResponseEntity.ok(showService.findShowbyHallId(hallId));
    }
}
