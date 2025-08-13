package com.gabrielle.quiz.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RoomStatus {
    WAITING("waiting"),
    PROGRESS("progress"),
    FINISHED("finished");

    @JsonValue
    private final String status;

    @JsonCreator
    public static RoomStatus fromString(String statusStr){
        for (RoomStatus status: RoomStatus.values()){
            if(status.getStatus().equalsIgnoreCase(statusStr)){
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid: " +  statusStr);
    }
}
