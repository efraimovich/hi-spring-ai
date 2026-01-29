package com.bharath.springai.stream;

import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bharath.springai.AiService;

import reactor.core.publisher.Flux;

@RestController
public class AnswerAnyThingStreamingController {

	@Autowired
	private AiService service;

//	@GetMapping("/stream")
//	public Flux<ChatResponse> askAnything(@RequestParam("message") String message) {
//		return service.streamChatResponse(message);
//	}

	 @GetMapping("/stream") 
	 public Flux<String> askAnything(@RequestParam("message") String message) { 
		 return service.streamAnswer(message); 
	} 
}