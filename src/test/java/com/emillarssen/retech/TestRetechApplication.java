package com.emillarssen.retech;

import org.springframework.boot.SpringApplication;

public class TestRetechApplication {

	public static void main(String[] args) {
		SpringApplication.from(RetechApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
