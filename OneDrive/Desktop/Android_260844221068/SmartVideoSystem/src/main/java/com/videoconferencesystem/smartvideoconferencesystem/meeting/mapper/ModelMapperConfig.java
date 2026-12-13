package com.videoconferencesystem.smartvideoconferencesystem.meeting.mapper;

import com.videoconferencesystem.smartvideoconferencesystem.meeting.dto.request.CreateMeetingRequest;
import com.videoconferencesystem.smartvideoconferencesystem.meeting.entity.Meeting;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }


}
