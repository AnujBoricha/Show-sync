package BookMoiveTicketV1.BookMoiveTicket.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String seatNumber; // e.g., A1, B5
    private String seatType;   // REGULAR, PREMIUM, VIP

    @ManyToOne
    private Hall hall;

}
