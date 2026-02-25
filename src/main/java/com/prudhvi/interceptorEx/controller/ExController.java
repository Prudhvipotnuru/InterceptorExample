package com.prudhvi.interceptorEx.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
public class ExController {
	@GetMapping("/greet")
	public String greet() {
		return "Namaste, How are you";
	}
	
	@GetMapping("/")
	public String welcome() {
		return "welcome to Prudhvi IT";
	}
}
