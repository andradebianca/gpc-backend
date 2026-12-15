package br.com.bianca.gpc_api;

import org.springframework.boot.SpringApplication;

public class TestGpcApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(GpcApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
