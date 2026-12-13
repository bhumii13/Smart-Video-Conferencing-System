package com.videoconferencesystem.smartvideoconferencesystem.meeting.service;

import com.videoconferencesystem.smartvideoconferencesystem.meeting.dto.request.CreateMeetingRequest;
import com.videoconferencesystem.smartvideoconferencesystem.meeting.dto.response.MeetingResponse;
import com.videoconferencesystem.smartvideoconferencesystem.meeting.entity.Meeting;

import java.util.List;

public interface MeetingService {

    MeetingResponse createMeeting(CreateMeetingRequest request);
    List<Meeting> getAllMeetings();
    Meeting getMeetingById(Integer meetingId);
    Meeting updateMeeting(Integer meetingId, Meeting meeting);
    void deleteMeetingById(Integer meetingId);
    Meeting startMeeting(Integer meetingId);
    Meeting endMeeting(Integer meetingId);
}
