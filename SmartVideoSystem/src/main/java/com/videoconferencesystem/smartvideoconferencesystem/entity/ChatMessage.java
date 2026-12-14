
package com.videoconferencesystem.smartvideoconferencesystem.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "chat_messages")
@Getter
@Setter
@NoArgsConstructor
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer meetingId;

    private Integer senderId;

    private String senderName;

    @Column(nullable = false, length = 2000)
    private String content;

    private LocalDateTime sentAt;
}
