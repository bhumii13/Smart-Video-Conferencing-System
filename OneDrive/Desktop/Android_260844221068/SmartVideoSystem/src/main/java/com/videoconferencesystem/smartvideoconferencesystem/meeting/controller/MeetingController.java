package com.videoconferencesystem.smartvideoconferencesystem.meeting.controller;


import com.videoconferencesystem.smartvideoconferencesystem.common.dto.ApiResponse;
import com.videoconferencesystem.smartvideoconferencesystem.meeting.dto.request.CreateMeetingRequest;
import com.videoconferencesystem.smartvideoconferencesystem.meeting.dto.response.MeetingResponse;
import com.videoconferencesystem.smartvideoconferencesystem.meeting.entity.Meeting;
import com.videoconferencesystem.smartvideoconferencesystem.meeting.service.MeetingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meetings")
public class MeetingController {

    public final MeetingService meetingService;

    public MeetingController(MeetingService meetingService) {
        this.meetingService = meetingService;
    }

   @PostMapping
    public ResponseEntity<ApiResponse<MeetingResponse>> createMeeting(
            @RequestBody CreateMeetingRequest request
   ){
        MeetingResponse response = meetingService.createMeeting(request);
        ApiResponse<MeetingResponse> apiResponse = new ApiResponse<>(
                "Success",
                "Meeting create Successfully",
                response
        );

        return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
   }

   @GetMapping
    public ResponseEntity<ApiResponse<List<Meeting>>> getAllMeetings(){

        List<Meeting> meetings = meetingService.getAllMeetings();

        ApiResponse<List<Meeting>> apiResponse = new ApiResponse<>(
                "Success",
                "Meeting fetched successfully",
                meetings
        );
        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
   }

    @GetMapping("/{meetingId}")
    public ResponseEntity<ApiResponse<Meeting>> getMeetingById(
            @PathVariable Integer meetingId) {

        Meeting meeting = meetingService.getMeetingById(meetingId);

        ApiResponse<Meeting> apiResponse =
                new ApiResponse<>(
                        "Success",
                        "Meeting fetched successfully.",
                        meeting
                );

        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/{meetingId}")
    public ResponseEntity<ApiResponse<Meeting>> updateMeeting(
            @PathVariable Integer meetingId,
            @RequestBody Meeting meeting) {

        Meeting updatedMeeting =
                meetingService.updateMeeting(meetingId, meeting);

        ApiResponse<Meeting> apiResponse =
                new ApiResponse<>(
                        "Success",
                        "Meeting updated successfully.",
                        updatedMeeting
                );

        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping("/{meetingId}")
    public ResponseEntity<ApiResponse<String>> deleteMeeting(
            @PathVariable Integer meetingId) {

        meetingService.deleteMeetingById(meetingId);

        ApiResponse<String> apiResponse =
                new ApiResponse<>(
                        "Success",
                        "Meeting deleted successfully.",
                        "Deleted"
                );

        return ResponseEntity.ok(apiResponse);
    }

    @PostMapping("/{meetingId}/start")
    public ResponseEntity<ApiResponse<Meeting>> startMeeting(
            @PathVariable Integer meetingId) {

        Meeting meeting = meetingService.startMeeting(meetingId);

        ApiResponse<Meeting> apiResponse =
                new ApiResponse<>(
                        "Success",
                        "Meeting started successfully.",
                        meeting
                );

        return ResponseEntity.ok(apiResponse);
    }

    @PostMapping("/{meetingId}/end")
    public ResponseEntity<ApiResponse<Meeting>> endMeeting(
            @PathVariable Integer meetingId) {

        Meeting meeting = meetingService.endMeeting(meetingId);

        ApiResponse<Meeting> apiResponse =
                new ApiResponse<>(
                        "Success",
                        "Meeting ended successfully.",
                        meeting
                );

        return ResponseEntity.ok(apiResponse);
    }
}
