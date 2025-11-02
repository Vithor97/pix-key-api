package com.pixmanager.pix_key_api;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootVersion;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PixKeyApiApplication {

	private static final Logger log = LoggerFactory.getLogger(PixKeyApiApplication.class);


	public static void main(String[] args) {
		SpringApplication.run(PixKeyApiApplication.class, args);
	}

	@PostConstruct
	public void logStartupInfo() {
		log.info("========================================");
		log.info("Java Version: {}", System.getProperty("java.version"));
		log.info("Spring Boot Version: {}", SpringBootVersion.getVersion());
		log.info("========================================");
	}

}
