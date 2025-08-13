package com.gabrielle.quiz.service;

import com.gabrielle.quiz.entity.TriviaRoomEntity;
import com.gabrielle.quiz.enums.RoomStatus;
import com.gabrielle.quiz.repository.TriviaRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TriviaRoomService {
    private final TriviaRoomRepository roomRepository;

    public TriviaRoomEntity createRoom(String name){
        TriviaRoomEntity room = new TriviaRoomEntity();
        room.setName(name);
        room.setStatus(RoomStatus.WAITING);
        return roomRepository.save(room);
    }

    public TriviaRoomEntity updateRoom(Long id, RoomStatus status){
        TriviaRoomEntity room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room Not Found"));
        room.setStatus(status);
        return roomRepository.save(room);
    }

    public List<TriviaRoomEntity> listRooms() {
        return roomRepository.findAll();
    }
}
