package org.example.customersupportchat.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.*;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // Endpoint client sẽ connect
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*")  // demo cho phép tất cả, production hãy
                .withSockJS();                  // bật SockJS fallback
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // Client gửi lên server phải có prefix này
        registry.setApplicationDestinationPrefixes("/app");
        // Server publish ra cho client subscribe
        registry.enableSimpleBroker("/topic"); // (có thể thêm "/queue" nếu cần)
    }
}
