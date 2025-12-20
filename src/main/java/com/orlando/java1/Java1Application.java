package com.orlando.java1;

import com.orlando.java1.persistence.entities.UserEntity;
import com.orlando.java1.persistence.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Java1Application {

	public static void main(String[] args) {
		SpringApplication.run(Java1Application.class, args);
	}

	@Bean
	CommandLineRunner init(UserRepository userRepository) {
		return args -> {
			// 1. Verificamos si el usuario ya existe antes de intentar guardarlo
			if (userRepository.findByUsername("orlando_pro").isEmpty()) {
				UserEntity user = UserEntity.builder()
						.username("orlando_pro")
						.password("12345")
						.email("orlando@example.com")
						.build();

				userRepository.save(user);
				System.out.println("✅ Usuario de prueba creado por primera vez.");
			} else {
				System.out.println("ℹ️ El usuario ya existe, saltando inserción.");
			}
		};
	}
}