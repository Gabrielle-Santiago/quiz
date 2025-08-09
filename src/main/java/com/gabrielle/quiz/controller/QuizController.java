package com.gabrielle.quiz.controller;

import com.gabrielle.quiz.dto.TriviaQuestion;
import com.gabrielle.quiz.dto.UserAnswer;
import com.gabrielle.quiz.service.TriviaClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/quiz")
public class QuizController {
    public TriviaClientService triviaService;

    @Autowired
    public QuizController(TriviaClientService triviaService) {
        this.triviaService = triviaService;
    }


    @GetMapping("/questions")
    public Mono<List<TriviaQuestion>> getQuestions() {
        return triviaService.getQuestions();
    }

    @PostMapping("/check")
    public ResponseEntity<Mono<Boolean>> checkAnswer(@RequestBody UserAnswer userAnswer) {
        Mono<Boolean> isCorrect = triviaService.checkUserAnswer(userAnswer);
        return ResponseEntity.ok(isCorrect);
    }
}
