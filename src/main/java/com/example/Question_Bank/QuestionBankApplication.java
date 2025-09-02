package com.example.Question_Bank;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;


@SpringBootApplication
//@SpringBootApplication ( )

@Component // Parent interface
@Service
@Repository
@Controller
@RestController
public class QuestionBankApplication implements CommandLineRunner {

	public static void main(String[] args) {
		System.out.println("Springgggggggg");
		SpringApplication.run(QuestionBankApplication.class, args);
	}


	@Override
	public void run(String... args) throws Exception {

		System.out.println("okjeskovfkso;k");

	}
}