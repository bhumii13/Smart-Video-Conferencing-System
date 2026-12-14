package com.videoconferencesystem.smartvideoconferencesystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.videoconferencesystem.smartvideoconferencesystem.entity.ChatMessage;

public interface ChatRepository extends JpaRepository <ChatMessage,Integer>{
	
	List<ChatMessage>findByMeetingId(Integer meetingId);

}
