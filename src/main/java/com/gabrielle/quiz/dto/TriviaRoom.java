package com.gabrielle.quiz.dto;

import com.gabrielle.quiz.enums.RoomStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TriviaRoom {
    private Long id;
    private List<Long> playerId;
    private List<TriviaQuestion> questions;
    private Map<Long, String> currentAnswers;
    private int currentQuestion;
    private RoomStatus status;
}
