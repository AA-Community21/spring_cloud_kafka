package com.kaffyCloud.kafconsume.parent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableAutoConfiguration
public class KafconsumeApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafconsumeApplication.class, args);
	}

}
