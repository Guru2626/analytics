//package com.pms.analytics.service;
//
//import com.pms.analytics.dto.TransactionDto;
//import com.pms.analytics.mapper.TransactionMapper;
//import com.pms.analytics.proto.TransactionEvent;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.kafka.annotation.KafkaListener;
//import org.springframework.stereotype.Service;
//
//@Service
//public class DemoConsumer {
//
//    @Autowired
//    private TransactionMapper mapper;
//
//    @KafkaListener(
//            topics = "transaction-topic",
//            groupId = "protobuf-consumer-group",
//            containerFactory = "protobufKafkaListenerContainerFactory"
//    )
//    public void consume(TransactionEvent event) {
//        TransactionDto dto = mapper.toDto(event);
//
//        System.out.println("Received DTO after mapping from Protobuf:");
//        System.out.println(dto);
//    }
//}
//
