package com.bharath.springai.tools;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bharath.springai.AiService;

@Controller
public class WeatherAgentController {

	@Autowired
	private AiService service;

	@GetMapping("/showWeatherAgent")
	public String showWeatherAgent() {
		return "weatherTool";
	}

	@PostMapping("/weatherAgent")
	public String weatherAgent(@RequestParam("query") String query, Model model) {
		String response = service.weatherQuery(query);
		model.addAttribute("weatherInfo", response);
		return "weatherTool";
	}
}