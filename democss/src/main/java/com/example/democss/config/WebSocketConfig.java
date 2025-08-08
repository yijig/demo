package com.example.democss.config;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import org.springframework.web.socket.config.annotation.*;



import com.example.democss.handler.ChatHandler;




@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {
    // @Override
    // public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
    //     registry.addHandler(new ChatHandler(), "/chat").setAllowedOrigins("*");
    // }

      @Autowired
    private ChatHandler chatHandler;

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(chatHandler, "/chat")
                .setAllowedOrigins("*")
                .addInterceptors(new MyHandshakeInterceptor());
    }

}