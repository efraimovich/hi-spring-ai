package com.bharath.springai.rag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bharath.springai.AiService;

@Controller
public class LegalDataBot {

	@Autowired
	private AiService service;

	@GetMapping("/showLegalDataBot")
	public String showLegalDataBot() {
		return "legalDataBot";

	}

	@PostMapping("/legalDataBot")
	public String legalDataBot(@RequestParam String query, Model model) {
		model.addAttribute("response",service.answerLegal(query));
		return "legalDataBot";

	}

}