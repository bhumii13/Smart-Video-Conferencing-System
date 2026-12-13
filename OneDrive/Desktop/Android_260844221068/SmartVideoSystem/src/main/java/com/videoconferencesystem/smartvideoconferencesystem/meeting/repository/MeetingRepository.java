package com.videoconferencesystem.smartvideoconferencesystem.meeting.repository;

import com.videoconferencesystem.smartvideoconferencesystem.meeting.entity.Meeting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MeetingRepository extends JpaRepository<Meeting, Integer> {

}
