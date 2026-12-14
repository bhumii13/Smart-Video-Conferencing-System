package com.videoconferencesystem.smartvideoconferencesystem.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.videoconferencesystem.smartvideoconferencesystem.entity.ChatMessage;
import com.videoconferencesystem.smartvideoconferencesystem.repository.ChatRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class ChatService {

	private final ChatRepository chatRepo;

	
	// save msg
	 public ChatMessage saveMessage(ChatMessage msg) {
		 msg.setId(null);
		 msg.setSentAt(LocalDateTime.now());
		 
		 return chatRepo.save(msg);
	 }
	 
	 //all msg
	 public List<ChatMessage> getAllMsg(Integer meetingId){
		 
		 return chatRepo.findByMeetingId(meetingId);
	 }
	 
	 //delete msg
	 public String deletemsg(Integer messageId) {

	        ChatMessage message = chatRepo.findById(messageId)
	                .orElseThrow(() ->
	                    new RuntimeException("Message not found"));

	        chatRepo.delete(message);
	        
	        return "Message deleted Successfully";

	 }
	
	
}
