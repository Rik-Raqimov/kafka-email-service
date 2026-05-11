package az.phaethon.Kafka.services;

import az.phaethon.Kafka.dtos.EmailEventDto;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class EmailProducerServices {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public void sendEmailEvent(EmailEventDto email) throws Exception {
        String json = objectMapper.writeValueAsString(email);
        kafkaTemplate.send("email-topic", json);
    }
}
