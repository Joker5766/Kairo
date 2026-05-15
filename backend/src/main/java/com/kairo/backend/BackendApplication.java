package com.kairo.backend;

import com.kairo.backend.entity.Problem;
import com.kairo.backend.repository.ProblemRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class BackendApplication implements CommandLineRunner{
	private final ProblemRepository problemRepository;

	public BackendApplication(ProblemRepository problemRepository) {
		this.problemRepository = problemRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Problem problem = new Problem("Array Search", "Easy");
		problemRepository.save(problem);
	}
}
