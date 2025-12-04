package com.pms.analytics.controller;

import com.pms.analytics.dto.TransactionDto;
import com.pms.analytics.service.DemoProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/producer")
public class ProducerController {

    @Autowired
    private DemoProducer demoProducer;

    @PostMapping("/send")
    public String sendMessage(@RequestBody TransactionDto transactionDto) {
        demoProducer.send(transactionDto);
        return "Message sent to Kafka successfully!";
    }
}
