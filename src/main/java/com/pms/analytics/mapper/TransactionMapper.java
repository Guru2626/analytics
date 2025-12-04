package com.pms.analytics.mapper;

import com.pms.analytics.dto.TransactionDto;
import com.pms.analytics.proto.TransactionEvent;
import com.google.protobuf.Timestamp;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class TransactionMapper {

    /** Convert DTO → Protobuf */
    public TransactionEvent toProtobuf(TransactionDto dto) {
        Instant instant = dto.getTimestamp();

        return TransactionEvent.newBuilder()
                .setTransactionId(dto.getTransactionId().toString())
                .setTradeId(dto.getTradeId().toString())
                .setPortfolioId(dto.getPortfolioId().toString())
                .setSymbol(dto.getSymbol())
                .setSide(dto.getSide().name())
                .setBuyPrice(dto.getBuyPrice().doubleValue())
                .setSellPrice(dto.getSellPrice().doubleValue())
                .setQuantity(dto.getQuantity())
                .setRemainingQuantity(dto.getRemainingQuantity())
                .setTimestamp(Timestamp.newBuilder()
                        .setSeconds(instant.getEpochSecond())
                        .setNanos(instant.getNano())
                        .build())
                .build();
    }

    /** Convert Protobuf → DTO */
    public TransactionDto toDto(TransactionEvent event) {
        Instant instant = Instant.ofEpochSecond(
                event.getTimestamp().getSeconds(),
                event.getTimestamp().getNanos()
        );

        TransactionDto dto = new TransactionDto();
        dto.setTransactionId(java.util.UUID.fromString(event.getTransactionId()));
        dto.setTradeId(java.util.UUID.fromString(event.getTradeId()));
        dto.setPortfolioId(java.util.UUID.fromString(event.getPortfolioId()));
        dto.setSymbol(event.getSymbol());
        dto.setSide(Enum.valueOf(TransactionDto.Side.class, event.getSide()));
        dto.setBuyPrice(java.math.BigDecimal.valueOf(event.getBuyPrice()));
        dto.setSellPrice(java.math.BigDecimal.valueOf(event.getSellPrice()));
        dto.setQuantity(event.getQuantity());
        dto.setRemainingQuantity(event.getRemainingQuantity());
        dto.setTimestamp(instant);

        return dto;
    }
}
