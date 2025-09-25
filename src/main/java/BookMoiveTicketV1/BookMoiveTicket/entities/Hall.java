package BookMoiveTicketV1.BookMoiveTicket.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hall {  // Cinema can have multiple halls/screens
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String hallName;
    private int totalSeats;

    @ManyToOne
    @JoinColumn(name = "cinema_id")
    private Cinema cinema;
}
