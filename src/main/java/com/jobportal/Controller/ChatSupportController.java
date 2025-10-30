package com.jobportal.Controller;

import java.time.LocalDateTime;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import com.jobportal.Entity.ChatSupport;

@Controller
@Component
@RequestMapping("/support")

public class ChatSupportController {
	
	@MessageMapping("/SendMessage")
	@SendTo("/topic/message")
	public ChatSupport sendMessage(ChatSupport message){
		message.setTimeStamp(LocalDateTime.now());
		return message;
	}


}
