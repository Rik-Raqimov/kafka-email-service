package az.phaethon.Kafka.services;
import az.phaethon.Kafka.dtos.EmailEventDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailConsumerService {
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "email-topic", groupId = "email-group")
    public void consume(String message){
        try {
            EmailEventDto dto = objectMapper.readValue(message, EmailEventDto.class);

            log.info("Received email event: {}", dto);

            sendEmail(dto);

        } catch (Exception e) {
            log.error("Error while processing email event", e);
        }
    }

    private void sendEmail(EmailEventDto dto) {
        log.info("Sending email to: {}", dto.getTo());
    }
}
