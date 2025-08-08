package com.example.democss.handler;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;

// import com.fasterxml.jackson.databind.JsonNode;
// import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

// public class ChatHandler extends TextWebSocketHandler {
//     private final Set<WebSocketSession> sessions = Collections.synchronizedSet(new HashSet<>());

//     @Override
//     public void afterConnectionEstablished(WebSocketSession session) {
//         sessions.add(session);
//     }

    
//     @Override
//     public void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
//         String payload = message.getPayload(); // 格式: username:message
//         String[] parts = payload.split(":", 2);
//         String username = parts[0];
//         String userMsg = parts[1];

//         String reply = username + "： " + userMsg;
//         String botReply = "機器人：我收到你說的「" + userMsg + "」了喔！";

//         for (WebSocketSession s : sessions) {
//             s.sendMessage(new TextMessage(reply));
//             s.sendMessage(new TextMessage(botReply));
//         }
//     }


//     @Override
//     public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
//         sessions.remove(session);
//     }
// }


@Component
public class ChatHandler extends TextWebSocketHandler {

    private final Map<String, WebSocketSession> userSessions = new ConcurrentHashMap<>();
    // private WebSocketSession adminSession;
     private final Map<String, WebSocketSession> adminSessions = new ConcurrentHashMap<>();
   
    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        String role = (String) session.getAttributes().get("role");
        String account = (String) session.getAttributes().get("account");

        if ("admin".equals(role)) {
            adminSessions.put(account, session);
            System.out.println("s");
        } else if ("user".equals(role)) {
            userSessions.put(account, session);
           System.out.println("z");
        }
    }

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String role = (String) session.getAttributes().get("role");
        System.out.println("在最上面");
        String account = (String) session.getAttributes().get("account");
        String msg = message.getPayload();
        String imgPath=null;
        WebSocketSession Y=null;
        // ObjectMapper mapper = new ObjectMapper();
        // JsonNode jsonNode =mapper.readTree(msg);

//         String type =jsonNode.get("type").asText();
//          String content =jsonNode.get("content").asText();
        


// System.out.println(type);
// System.out.println(content);
System.out.println("s");
      System.out.println(msg);
      System.out.println("有在上面");
         System.out.println(account);
        
            
      for (WebSocketSession admin : adminSessions.values()){
                   if(admin != null && admin.isOpen()){

                 Y=admin;
                   }

                }
    if (msg.startsWith("[sticker]")) {
      imgPath= msg.substring(9);
   
   }      
                


        if ("user".equals(role)&&  Y !=null && Y.isOpen() ) {
  System.out.println(account);
      WebSocketSession X=userSessions.get(account);           
             if (msg.startsWith("[sticker]")) {
                 X.sendMessage(new TextMessage("<img src='" + imgPath + "' width='100'>"));
            for (WebSocketSession admin : adminSessions.values()){
              
            admin.sendMessage(new TextMessage(account+"::"+"<img src='" + imgPath + "' width='100'>"));
            }
             }
             else{
             X.sendMessage(new TextMessage(msg));
              for (WebSocketSession admin : adminSessions.values()){
              
            admin.sendMessage(new TextMessage(account+"::"+msg));
            }
        }

        }
        else if ("admin".equals(role)) {
            String[] parts = msg.split("::", 2);
            System.out.println("xxx");
            
            if (parts.length == 2) {
                String targetAccount = parts[0];
                String x = parts[1];
                System.out.println(targetAccount);
                System.out.println(x);
                WebSocketSession targetSession = userSessions.get(targetAccount);
                System.out.println(targetSession);
                if (targetSession != null && targetSession.isOpen()) {
                    System.out.println("有進來嗎");
                    targetSession.sendMessage(new TextMessage("管理員：" + x));
                      for (WebSocketSession admin : adminSessions.values()){
              
            admin.sendMessage(new TextMessage(targetAccount+"::"+x));
            }
                }
               
            }
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        String account = (String) session.getAttributes().get("account");
         String role = (String) session.getAttributes().get("role");
          if ("user".equals(role) ) {
  
            userSessions.remove(account);
          }
            else if ("admin".equals(role)){
                adminSessions.remove(account);
            }    
    }
}