package com.rikkei.banking.dto;

public record TransferResponse(
        String transactionId,
        String status,
        String message,
        Double amount,
        String timestamp
) {}
