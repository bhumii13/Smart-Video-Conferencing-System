package com.videoconferencesystem.smartvideoconferencesystem.meeting.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Meetings")
public class Meeting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MeetingId")
    private Integer meetingId;

    @Column(name = "UserId")
    private Integer userId;

    @Column(name = "Title")
    private String title;

    @Column(name = "Meeting_code", unique = true)
    private String meetingCode;

    @Column(name = "Meeting_Date")
    private LocalDate meetingDate;

    @Column(name = "Start_Time")
    private LocalTime startTime;

    @Column(name = "End_Time")
    private LocalTime endTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "Status")
    private MeetingStatus status;
}
