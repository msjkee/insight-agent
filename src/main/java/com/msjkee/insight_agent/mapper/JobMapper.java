package com.msjkee.insight_agent.mapper;

import com.msjkee.insight_agent.entity.Job;
import com.msjkee.insight_agent.model.CreateJobResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface JobMapper {
    @Mapping(source = "id", target = "id")
    @Mapping(source = "status", target = "status")
    @Mapping(source = "createdAt", target = "createdAt")
    CreateJobResponse toCreateJobResponse(Job job);
}
