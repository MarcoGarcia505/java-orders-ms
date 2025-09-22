package com.trainibit.orders.orders_ms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class OrdersMsApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrdersMsApplication.class, args);
	}

}
