package com.gabrielle.quiz.service;

import com.gabrielle.quiz.dto.TriviaQuestion;
import com.gabrielle.quiz.dto.TriviaResponse;
import com.gabrielle.quiz.dto.UserAnswer;
import com.gabrielle.quiz.repository.TriviaQuestionRepository;
import com.gabrielle.quiz.repository.TriviaRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class TriviaClientService {

    private final WebClient webClient;
    private final TriviaQuestionRepository triviaRepository;

    @Autowired
    public TriviaClientService(WebClient webClient, TriviaQuestionRepository triviaRepository) {
        this.webClient = webClient;
        this.triviaRepository = triviaRepository;
    }

    public Mono<List<TriviaQuestion>> getQuestions(){
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("amount", 15)
                        .queryParam("type", "multiple")
                        .build())
                .retrieve()
                .bodyToMono(TriviaResponse.class)
                .map(TriviaResponse::getResults)
                .map(triviaRepository::saveAll);
    }


    public Mono<Boolean> checkUserAnswer(UserAnswer userAnswer) {
        return Mono.fromCallable(() ->
                triviaRepository.findById(userAnswer.getQuestionId())
                        .map(q -> q.getCorrectAnswer().equalsIgnoreCase(userAnswer.getAnswerUser()))
                        .orElse(false)
        );
    }

    @Service
    @RequiredArgsConstructor
    public static class TrivaRoomService {
        private final TriviaRoomRepository roomRepository;


    }
}
