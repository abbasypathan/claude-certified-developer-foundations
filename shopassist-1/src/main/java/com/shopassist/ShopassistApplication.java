package com.shopassist;

import com.shopassist.config.ClaudeConfig;
import com.shopassist.config.AnthropicModelsProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties({ClaudeConfig.class, AnthropicModelsProperties.class})
public class ShopassistApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShopassistApplication.class, args);
	}

}
