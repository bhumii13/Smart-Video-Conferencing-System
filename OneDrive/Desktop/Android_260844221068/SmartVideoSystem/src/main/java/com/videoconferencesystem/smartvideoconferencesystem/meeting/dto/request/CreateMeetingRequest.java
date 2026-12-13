package com.videoconferencesystem.smartvideoconferencesystem.meeting.dto.request;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class CreateMeetingRequest {

    private Integer userId;
    private String title;
    private LocalDate meetingDate;
    private LocalTime startTime;
    private LocalTime endTime;
}
