package com.pms.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionDto {

    private UUID transactionId;
    private UUID tradeId;
    private UUID portfolioId;
    private String symbol;
    private Side side;
    private BigDecimal buyPrice;
    private BigDecimal sellPrice;
    private long quantity;
    private long remainingQuantity;
    private Instant timestamp;


    public enum Side {
        BUY,
        SELL
    }


}
