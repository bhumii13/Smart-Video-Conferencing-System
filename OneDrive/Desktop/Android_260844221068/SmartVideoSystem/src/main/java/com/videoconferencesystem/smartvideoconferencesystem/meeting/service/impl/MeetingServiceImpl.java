package com.videoconferencesystem.smartvideoconferencesystem.meeting.service.impl;

import com.videoconferencesystem.smartvideoconferencesystem.exception.ResourceNotFoundException;
import com.videoconferencesystem.smartvideoconferencesystem.meeting.dto.request.CreateMeetingRequest;
import com.videoconferencesystem.smartvideoconferencesystem.meeting.dto.response.MeetingResponse;
import com.videoconferencesystem.smartvideoconferencesystem.meeting.entity.Meeting;
import com.videoconferencesystem.smartvideoconferencesystem.meeting.entity.MeetingStatus;
import com.videoconferencesystem.smartvideoconferencesystem.meeting.repository.MeetingRepository;
import com.videoconferencesystem.smartvideoconferencesystem.meeting.service.MeetingService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MeetingServiceImpl implements MeetingService {

    private final MeetingRepository meetingRepository;
    private final ModelMapper modelMapper;

    public MeetingServiceImpl(MeetingRepository meetingRepository, ModelMapper modelMapper) {
        this.meetingRepository = meetingRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public MeetingResponse createMeeting(CreateMeetingRequest request) {

        Meeting meeting = new Meeting();

        meeting.setUserId(request.getUserId());
        meeting.setTitle(request.getTitle());
        meeting.setMeetingDate(request.getMeetingDate());
        meeting.setStartTime(request.getStartTime());
        meeting.setEndTime(request.getEndTime());
        meeting.setStatus(MeetingStatus.SCHEDULED);
        meeting.setMeetingCode(generateMeetingCode());
        System.out.println("Before Save = " + meeting);

        Meeting savedMeeting = meetingRepository.save(meeting);

        MeetingResponse response = new MeetingResponse();
        response.setMeetingId(savedMeeting.getMeetingId());
        response.setUserId(savedMeeting.getUserId());
        response.setTitle(savedMeeting.getTitle());
        response.setMeetingCode(savedMeeting.getMeetingCode());
        response.setMeetingDate(savedMeeting.getMeetingDate());
        response.setStartTime(savedMeeting.getStartTime());
        response.setEndTime(savedMeeting.getEndTime());

        return response;
    }

    @Override
    public List<Meeting> getAllMeetings() {

        return meetingRepository.findAll();
    }

    @Override
    public Meeting getMeetingById(Integer meetingId) {

        return meetingRepository.findById(meetingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Meeting Not Found with id: "+meetingId
                        ));
    }

    @Override
    public Meeting updateMeeting(Integer meetingId, Meeting meeting) {

        Meeting existingMeeting = meetingRepository.findById(meetingId).orElseThrow(()->
                new ResourceNotFoundException(
                        "Meeting Not Found with id: "+meetingId
                ));


           existingMeeting.setTitle(meeting.getTitle());
           existingMeeting.setMeetingCode(generateMeetingCode());
           existingMeeting.setMeetingDate(meeting.getMeetingDate());
           existingMeeting.setStartTime(meeting.getStartTime());
           existingMeeting.setEndTime(meeting.getEndTime());
           existingMeeting.setStatus(meeting.getStatus());
           return meetingRepository.save(existingMeeting);


    }

    @Override
    public void deleteMeetingById(Integer meetingId) {

       Meeting meeting = meetingRepository.findById(meetingId)
               .orElseThrow(()->
                       new ResourceNotFoundException(
                               "Meeting Not Found with id: "+meetingId
                       ));

       meetingRepository.delete(meeting);

    }

    @Override
    public Meeting startMeeting(Integer meetingId) {

        Meeting existingMeeting = meetingRepository.findById(meetingId).orElseThrow(()->
                new ResourceNotFoundException(
                        "Meeting Not Found with id: "+meetingId
                ));

            existingMeeting.setStatus(MeetingStatus.ONGOING);
            return meetingRepository.save(existingMeeting);

    }

    @Override
    public Meeting endMeeting(Integer meetingId) {

        Meeting existingMeeting = meetingRepository.findById(meetingId).orElseThrow(()->
                new ResourceNotFoundException(
                        "Meeting Not Found with id: "+meetingId
                ));

            existingMeeting.setStatus(MeetingStatus.COMPLETED);
            return meetingRepository.save(existingMeeting);


    }

    private String generateMeetingCode() {
        return UUID.randomUUID().toString().replace("-", "");
    }
}
