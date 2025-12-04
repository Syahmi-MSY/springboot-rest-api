package com.example.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// The @SpringBootApplication annotation is a convenience annotation that adds:
// 1. @Configuration: Tags the class as a source of bean definitions for the application context.
// 2. @EnableAutoConfiguration: Tells Spring Boot to start adding beans based on classpath settings,
//    other beans, and various property settings (e.g., automatically configuring the database connection).
// 3. @ComponentScan: Tells Spring to look for other components (like Controllers, Services, Repositories) 
//    in the current package (com.example.api) and its sub-packages.
@SpringBootApplication
public class SpringbootRestApiApplication {

    // The main method uses Spring Boot's SpringApplication.run() method 
    // to launch the application.
	public static void main(String[] args) {
		SpringApplication.run(SpringbootRestApiApplication.class, args);
	}
}