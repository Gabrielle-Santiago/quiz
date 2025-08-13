package com.gabrielle.quiz.controller;

import com.gabrielle.quiz.entity.TriviaRoomEntity;
import com.gabrielle.quiz.enums.RoomStatus;
import com.gabrielle.quiz.service.TriviaRoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/rooms")
@RequiredArgsConstructor
public class TriviaRoomController {
    private final TriviaRoomService roomService;

    @PostMapping
    public ResponseEntity<TriviaRoomEntity> createRoom(@RequestParam String name){
        return ResponseEntity.ok(roomService.createRoom(name));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<TriviaRoomEntity> updateRoom(
            @PathVariable Long id,
            @RequestBody Map<String, String> payload) {
        RoomStatus status = RoomStatus.fromString(payload.get("status"));
        return ResponseEntity.ok(roomService.updateRoom(id, status));
    }

    @GetMapping
    public ResponseEntity<List<TriviaRoomEntity>> listRooms(){
        return ResponseEntity.ok(roomService.listRooms());
    }
}
