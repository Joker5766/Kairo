package com.kairo.backend.controller;

import com.kairo.backend.entity.Problem;
import com.kairo.backend.repository.ProblemRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProblemController {

    private final ProblemRepository problemRepository;

    public ProblemController(ProblemRepository problemRepository) {
        this.problemRepository = problemRepository;
    }

    @GetMapping("/problems")
    public List<Problem> getProblems() {
        return problemRepository.findAll();
    }
}