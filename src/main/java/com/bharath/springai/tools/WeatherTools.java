package com.bharath.springai.tools;

import org.springframework.ai.tool.annotation.Tool;

public class WeatherTools {

	@Tool(description = "get weather for a city", returnDirect = true)
	public String getWeather(String city) {
		System.out.println("getWeather in city: " + city);
		return "The current weather in " + city 
				+ "is 40 degrees with light winds";

	}

}
