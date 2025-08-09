package com.gabrielle.quiz.repository;

import com.gabrielle.quiz.dto.TriviaQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TriviaQuestionRepository extends JpaRepository<TriviaQuestion, Long> {
}