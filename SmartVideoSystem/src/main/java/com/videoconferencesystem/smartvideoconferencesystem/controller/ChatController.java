package com.videoconferencesystem.smartvideoconferencesystem.controller;

import java.util.List;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.videoconferencesystem.smartvideoconferencesystem.entity.ChatMessage;
import com.videoconferencesystem.smartvideoconferencesystem.service.ChatService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;
    private final SimpMessagingTemplate msgTemplate;

    @MessageMapping("/chat.send")
    public void sendMessage(ChatMessage msg) {

        ChatMessage savedMsg = chatService.saveMessage(msg);

        msgTemplate.convertAndSend(
                "/topic/meeting/" + savedMsg.getMeetingId(),
                savedMsg
        );
    }

    @GetMapping("/meeting/{meetingId}")
    public List<ChatMessage> getMsg(
            @PathVariable Integer meetingId) {

        return chatService.getAllMsg(meetingId);
    }

    @DeleteMapping("/{messageId}")
    public String deleteMsg(@PathVariable Integer messageId) {

        return chatService.deletemsg(messageId);
    }
}
