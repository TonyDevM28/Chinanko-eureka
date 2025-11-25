package com.chinanko.chinanko_eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer // <--- ¡Esta línea es vital!
public class ChinankoEurekaApplication {

	public static void main(String[] args) {
		SpringApplication.run(ChinankoEurekaApplication.class, args);
	}

}
