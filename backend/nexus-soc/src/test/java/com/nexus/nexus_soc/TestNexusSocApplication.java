package com.nexus.nexus_soc;

import org.springframework.boot.SpringApplication;

public class TestNexusSocApplication {

	public static void main(String[] args) {
		SpringApplication.from(NexusSocApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
