package com.example.demoWithRestAPIAndJS;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;// For ASync



//-------------------

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication

@EnableAsync 


public class DemoWithRestApiAndJsApplication implements CommandLineRunner{
	
	
	@Autowired
	private MessageSender messageSender;

	public static void main(String[] args) {
		SpringApplication.run(DemoWithRestApiAndJsApplication.class, args);
	}

	
	
	 @Override
	    public void run(String... args) throws Exception {
	        // Send a test message
	        messageSender.sendMessage("Hello from Spring Boot and Docker!----1");
	    }
}
