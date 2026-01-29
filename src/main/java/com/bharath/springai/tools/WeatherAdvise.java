package com.bharath.springai.tools;

import org.springframework.ai.tool.annotation.Tool;

public class WeatherAdvise {


	@Tool(description = "Provides weather related advice based on the given weather condition", returnDirect = true)
	public String getWeatherAdvice(String weather) {
		System.out.println("getWeatherAdvice");

		if (weather.toLowerCase().contains("rain")) {
			return "Carry an umbrella! It is expected to rain";
		} else if (weather.toLowerCase().contains("cold")) {
			return "Wear warm clothes,Its going to be chilly";
		} else {
			return "Weather looks fine! Enjoy your day";
		}

	}

}
