package com.pms.analytics.service;

import com.google.protobuf.Timestamp;
import com.google.protobuf.util.JsonFormat;
import com.pms.analytics.dto.TransactionDto;
import com.pms.analytics.mapper.TransactionMapper;
import com.pms.analytics.proto.TransactionEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

@Service
public class DemoProducer {

    private static final String TOPIC = "transaction-topic";

    @Autowired
    private TransactionMapper mapper;

    @Autowired
    private KafkaTemplate<String, TransactionEvent> kafkaTemplate;

    public void send(TransactionDto dto) {

        TransactionEvent event = mapper.toProtobuf(dto);

        // ====== PRINT HUMAN-READABLE PROTOBUF (JSON FORMAT) ======
        try {
            // Convert Timestamp to ISO 8601
            String isoTimestamp = timestampToIso(event.getTimestamp());

            String json = JsonFormat.printer()
                    .includingDefaultValueFields()
                    .print(event);

            // Replace protobuf timestamp in JSON with ISO format
            json = json.replace(
                    String.valueOf(event.getTimestamp().getSeconds()),
                    isoTimestamp
            );

            System.out.println("\n=== PROTOBUF OBJECT (JSON FORMAT WITH ISO TIMESTAMP) ===");
            System.out.println(json);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ====== PRINT RAW SERIALIZED BYTES ======
        byte[] serialized = event.toByteArray();
        System.out.println("\n=== PROTOBUF SERIALIZED BYTES ===");
        System.out.println("Length: " + serialized.length);
        System.out.println("HEX: " + bytesToHex(serialized));

        // ====== SEND TO KAFKA ======
        kafkaTemplate.send(TOPIC, event);
        System.out.println("\nSent PROTOBUF message to Kafka.");
    }

    private String timestampToIso(Timestamp ts) {
        Instant instant = Instant.ofEpochSecond(ts.getSeconds(), ts.getNanos());
        return DateTimeFormatter.ISO_INSTANT.format(instant);
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X ", b));
        }
        return sb.toString();
    }
}
