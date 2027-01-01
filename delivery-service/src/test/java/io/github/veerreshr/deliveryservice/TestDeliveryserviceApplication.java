package io.github.veerreshr.deliveryservice;

import org.springframework.boot.SpringApplication;

public class TestDeliveryserviceApplication {

	public static void main(String[] args) {
		SpringApplication.from(DeliveryserviceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
