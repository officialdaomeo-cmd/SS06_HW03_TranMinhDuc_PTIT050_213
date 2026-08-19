package com.rikkei.banking.tool;

import com.rikkei.banking.dto.TransferRequest;
import com.rikkei.banking.dto.TransferResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import java.util.function.Function;

@Service("bankTransferTool")
@Description("Thực hiện giao dịch chuyển khoản ngân hàng")
public class BankTransferTool implements Function<TransferRequest, TransferResponse> {

    private static final Logger logger = LoggerFactory.getLogger(BankTransferTool.class);

    @Override
    public TransferResponse apply(TransferRequest request) {
        logger.info("Đang xử lý yêu cầu chuyển khoản: {}", request);

        // Giả lập logic chuyển khoản
        String transactionId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        
        logger.info("Chuyển khoản thành công! Mã giao dịch: {}", transactionId);

        return new TransferResponse(
                transactionId,
                "SUCCESS",
                "Chuyển khoản thành công đến tài khoản " + request.toAccount() + " tại " + request.toBank(),
                request.amount(),
                timestamp
        );
    }
}
