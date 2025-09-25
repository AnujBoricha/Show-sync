package BookMoiveTicketV1.BookMoiveTicket.services;
import lombok.RequiredArgsConstructor;
import BookMoiveTicketV1.BookMoiveTicket.entities.Show;
import BookMoiveTicketV1.BookMoiveTicket.entities.Seat;
import BookMoiveTicketV1.BookMoiveTicket.entities.Booking;
import BookMoiveTicketV1.BookMoiveTicket.repositories.BookingRepository;
import BookMoiveTicketV1.BookMoiveTicket.repositories.SeatRepository;
import BookMoiveTicketV1.BookMoiveTicket.repositories.ShowRepository;
import BookMoiveTicketV1.BookMoiveTicket.services.BookingService;
import BookMoiveTicketV1.BookMoiveTicket.util.RedisLockUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookingServiceImplementation implements BookingService {
    private final BookingRepository bookingRepository;
    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;
    private final RedisLockUtil redisLockUtil;

    private static final long LOCK_CHECKTIMEOUT = 60;

    @Override
    @Transactional
    public Booking bookSeats(Long ShowId, List<Long> seatIds, String userId) {
        Show show = showRepository.findById(ShowId)
                .orElseThrow(() -> new RuntimeException("Show not found"));

        List<Seat> lockedSeats = new ArrayList<>();

        try{
            for(Long seatId : seatIds){
                String lockKey = "seat-lock:" + ShowId + ":" + seatId;

                boolean locked  = redisLockUtil.lockSeat(lockKey, userId, LOCK_CHECKTIMEOUT);
                if(!locked){
                    throw new RuntimeException("Seat lock has been expired");
                }

                Seat seat = seatRepository.findById(seatId)
                        .orElseThrow(() -> new RuntimeException("Seat not found"));

                lockedSeats.add(seat);
            }

            Booking booking = Booking.builder()
                    .userId(userId)
                    .show(show)
                    .seats(lockedSeats)
                    .bookingTime(LocalDateTime.now())
                    .paymentStatus("PENDING") // will update after payment
                    .build();
            return bookingRepository.save(booking);
        }catch (Exception e){
            // unlock all seats if booking fails
            for (Long seatId : seatIds) {
                String lockKey = "seat-lock:" + ShowId + ":" + seatId;
                redisLockUtil.unlockSeat(lockKey, userId);
            }
            throw e;
        }
    }
}
