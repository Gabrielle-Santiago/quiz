package com.gabrielle.quiz.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserAnswer {
    private String answerUser;
    private Long questionId;

    public UserAnswer(String answerUser, Long questionId) {
        this.answerUser = answerUser;
        this.questionId = questionId;
    }
}
