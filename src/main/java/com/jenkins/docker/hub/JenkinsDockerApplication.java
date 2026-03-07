package com.jenkins.docker.hub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class JenkinsDockerApplication {
	@GetMapping("/get-message")
	public String getMessage() {
		return "Welcome to the jenkins docker with jenkins file automation";
	}

	public static void main(String[] args) {
		SpringApplication.run(JenkinsDockerApplication.class, args);
	}

}
