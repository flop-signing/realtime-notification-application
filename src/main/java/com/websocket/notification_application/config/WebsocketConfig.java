package com.websocket.notification_application.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebsocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        config.enableSimpleBroker("/topic");  // prefix to broadcast message
        config.setApplicationDestinationPrefixes("/app");    // prefix to define the endpoint url

        // for multiple usecases then the endpoints should loolk like
        // /topic/cricket
        // /topic/others
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // this /ws defines the websocket endpoints that client used to websocket connection
        registry.addEndpoint("/ws")
                .setAllowedOrigins("*")
                .withSockJS();
    }
}
