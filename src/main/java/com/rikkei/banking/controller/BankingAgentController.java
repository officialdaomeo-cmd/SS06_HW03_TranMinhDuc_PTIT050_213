package com.rikkei.banking.controller;

import com.rikkei.banking.dto.ApiResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/agent")
public class BankingAgentController {

    private final ChatClient chatClient;

    public BankingAgentController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem("Bạn là một trợ lý ảo ngân hàng (Banking Agent). Nhiệm vụ của bạn là giúp người dùng thực hiện các giao dịch ngân hàng như chuyển khoản. Hãy sử dụng công cụ bankTransferTool khi cần thiết. Luôn trả lời bằng tiếng Việt một cách lịch sự, thân thiện và cung cấp đầy đủ thông tin (như mã giao dịch, số tiền, trạng thái) nếu giao dịch thành công.")
                .build();
    }

    @GetMapping("/chat")
    public ApiResponse<String> chat(@RequestParam String prompt) {
        String response = chatClient.prompt()
                .user(prompt)
                .functions("bankTransferTool")
                .call()
                .content();

        return ApiResponse.success(response);
    }
}
