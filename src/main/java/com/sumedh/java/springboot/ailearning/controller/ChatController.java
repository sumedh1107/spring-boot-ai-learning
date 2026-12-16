package com.sumedh.java.springboot.ailearning.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class ChatController {

	private final ChatClient chatClient;
	
	public ChatController(ChatClient.Builder builder ) { 
			this.chatClient = builder.build();
	}
	
	@GetMapping("/chat")
	public ResponseEntity<String> chat(@RequestParam String q){
		//we should return response from chatclient prompt 
		//return ResponseEntity.ok("hello from chat");
		var resultResponse = chatClient.prompt()
							.user(q)
							.call()
							.content();
		return ResponseEntity.ok(resultResponse);
	}
}
