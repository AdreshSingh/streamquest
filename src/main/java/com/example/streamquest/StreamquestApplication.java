package com.example.streamquest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;



@RestController
@SpringBootApplication
public class StreamquestApplication {

	public static void main(String[] args) {
		SpringApplication.run(StreamquestApplication.class, args);
	}

	// @GetMapping("/")
	// public String getGreeString(@RequestParam(name = "param", required = false, defaultValue = "Guest") String param) {
	// 	return "Welcome to Streamquest, " + param + "!";
	// }
	
	// @PostMapping("/addbookspecial")
	// public String postMethodName(@RequestBody Book book) {
	// 	bookService.addBook(book);
	// 	return "Book added successfully!";
	// }
	

}