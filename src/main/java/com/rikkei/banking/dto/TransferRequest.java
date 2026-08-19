package com.rikkei.banking.dto;

import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

@JsonClassDescription("Request chứa thông tin để thực hiện chuyển khoản ngân hàng")
public record TransferRequest(
        @JsonProperty(required = true)
        @JsonPropertyDescription("Số tài khoản người gửi (ví dụ: ACC-123)")
        String fromAccount,

        @JsonProperty(required = true)
        @JsonPropertyDescription("Số tài khoản người nhận (ví dụ: 987654321)")
        String toAccount,

        @JsonProperty(required = true)
        @JsonPropertyDescription("Tên ngân hàng của người nhận (ví dụ: Vietcombank)")
        String toBank,

        @JsonProperty(required = true)
        @JsonPropertyDescription("Số tiền cần chuyển")
        Double amount,

        @JsonProperty(required = true)
        @JsonPropertyDescription("Nội dung chuyển khoản")
        String message
) {}
