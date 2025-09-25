package BookMoiveTicketV1.BookMoiveTicket.util;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
@RequiredArgsConstructor

public class RedisLockUtil {
    private final StringRedisTemplate redisTemplate;

    public boolean lockSeat(String seatKey, String userId, long timeoutSeconds){
            return Boolean.TRUE.equals(redisTemplate.opsForValue().setIfAbsent(seatKey, userId, Duration.ofSeconds(timeoutSeconds)));
    }

    public void unlockSeat(String seatKey, String userId){
            String currentUser = redisTemplate.opsForValue().get(seatKey);
            if(userId.equals(currentUser)){
                redisTemplate.delete(seatKey);
            }
    }

}
