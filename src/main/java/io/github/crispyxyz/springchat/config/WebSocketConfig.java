package io.github.crispyxyz.springchat.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // 1. 启用一个简单的内存消息代理，所有以 "/topic" 开头的目标都经由此代理。
        config.enableSimpleBroker("/topic");
        // 2. 设置应用目的前缀，客户端发给服务器的消息，目标需以 "/app" 开头。
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // 3. 注册一个 "/gs-guide-websocket" 的端点，客户端通过它建立连接。
        // 开启SockJS作为备选方案，以兼容不支持WebSocket的环境。
        registry.addEndpoint("/ws-sockjs").withSockJS();
        registry.addEndpoint("/ws");
    }
}