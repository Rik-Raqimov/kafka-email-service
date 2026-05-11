package az.phaethon.Kafka.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmailEventDto {
    private String to;
    private String subject;
    private String body;
}