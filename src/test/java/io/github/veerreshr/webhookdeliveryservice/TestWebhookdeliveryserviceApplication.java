package io.github.veerreshr.webhookdeliveryservice;

import org.springframework.boot.SpringApplication;

public class TestWebhookdeliveryserviceApplication {

	public static void main(String[] args) {
		SpringApplication.from(WebhookdeliveryserviceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
