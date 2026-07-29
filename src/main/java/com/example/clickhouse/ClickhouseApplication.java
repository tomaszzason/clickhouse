package com.example.clickhouse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.data.r2dbc.autoconfigure.DataR2dbcAutoConfiguration;

@SpringBootApplication(exclude = {
		DataR2dbcAutoConfiguration.class
})
public class ClickhouseApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClickhouseApplication.class, args);
	}

}
