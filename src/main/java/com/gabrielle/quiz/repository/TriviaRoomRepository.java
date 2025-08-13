package com.gabrielle.quiz.repository;

import com.gabrielle.quiz.entity.TriviaRoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TriviaRoomRepository extends JpaRepository<TriviaRoomEntity, Long> {
}
