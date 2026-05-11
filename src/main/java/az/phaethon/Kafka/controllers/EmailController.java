package az.phaethon.Kafka.controllers;

import az.phaethon.Kafka.dtos.EmailEventDto;
import az.phaethon.Kafka.services.EmailProducerServices;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class EmailController {
    private final EmailProducerServices emailProducerServices;


    @PostMapping("/send-email")
    public String sendEmail(@RequestBody EmailEventDto email) throws Exception {
        emailProducerServices.sendEmailEvent(email);
        return "Event sent to Kafka";
    }
}
