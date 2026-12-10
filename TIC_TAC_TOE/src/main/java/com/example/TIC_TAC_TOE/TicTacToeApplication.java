package com.example.TIC_TAC_TOE;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TicTacToeApplication {

	public static void main(String[] args) {
		DatabaseConfig.createDatabase();
		SpringApplication.run(TicTacToeApplication.class, args);


	}

}
