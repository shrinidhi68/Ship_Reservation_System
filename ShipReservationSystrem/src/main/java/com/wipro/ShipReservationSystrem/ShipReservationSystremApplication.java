package com.wipro.ShipReservationSystrem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;


@SpringBootApplication
public class ShipReservationSystremApplication extends SpringBootServletInitializer  {
	
	
	protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
		return builder;
	}
	public static void main(String[] args) {
		SpringApplication.run(ShipReservationSystremApplication.class, args);
		
	}

}
