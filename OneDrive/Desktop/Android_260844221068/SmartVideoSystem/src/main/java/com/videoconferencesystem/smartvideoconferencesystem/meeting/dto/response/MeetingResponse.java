package com.videoconferencesystem.smartvideoconferencesystem.meeting.dto.response;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class MeetingResponse {

    private Integer meetingId;
    private Integer userId;
    private String title;
    private String meetingCode;
    private LocalDate meetingDate;
    private LocalTime startTime;
    private LocalTime endTime;
}
