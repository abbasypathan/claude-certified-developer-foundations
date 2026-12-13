package com.shopassist;

import com.shopassist.config.GeminiConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(GeminiConfig.class)
public class ShopassistApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShopassistApplication.class, args);
	}
}
