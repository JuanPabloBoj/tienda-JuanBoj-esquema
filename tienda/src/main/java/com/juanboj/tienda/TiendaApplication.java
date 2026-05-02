package com.juanboj.tienda;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Slf4j
@SpringBootApplication
public class TiendaApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(TiendaApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        log.info("Todo funciona...");


       BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
System.out.println(encoder.encode("5678"));

    }


}
