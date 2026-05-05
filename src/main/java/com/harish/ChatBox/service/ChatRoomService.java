package com.harish.ChatBox.service;

import com.harish.ChatBox.entity.ChatRoom;
import com.harish.ChatBox.repository.ChatRoomRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatRoomService {

    @Autowired
    private ChatRoomRepository chatRoomRepository;

    public java.util.List<ChatRoom> getAllRooms() {
        return chatRoomRepository.findAll();
    }

    // --- Get by id (throws if not found) ---
    public ChatRoom getRoomById(Long id) {
        return chatRoomRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ChatRoom not found with id: " + id));
    }

    // --- Delete by id (load first, then delete) ---
    public void deleteRoomById(Long id) {
        ChatRoom room = getRoomById(id); // reuses the method above; throws if not found
        chatRoomRepository.delete(room);
    }
    // POST method - Create a new chat room
    public ChatRoom createRoom(ChatRoom chatRoom) {
        return chatRoomRepository.save(chatRoom);
    }

    // --- If you specifically want to use a JPA reference (no DB hit until needed) ---
    // NOTE: On Spring Data JPA 3.x, use getReferenceById (getById was replaced).
//    public void deleteRoomByIdUsingReference(Long id) {
//        ChatRoom ref = chatRoomRepository.getReferenceById(id); // lazy reference
//        // Optionally force existence check:
//        // ref.getId(); // touching a field may trigger EntityNotFoundException if missing
//        chatRoomRepository.delete(ref);
//    }
}
