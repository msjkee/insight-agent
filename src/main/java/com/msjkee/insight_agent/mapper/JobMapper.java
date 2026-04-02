package com.msjkee.insight_agent.mapper;

import com.msjkee.insight_agent.entity.Job;
import com.msjkee.insight_agent.model.response.CreateJobResponse;
import com.msjkee.insight_agent.model.response.GetJobByIdResponse;
import com.msjkee.insight_agent.model.response.GetJobResultResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface JobMapper {
    // Job to CreateJobResponse
    @Mapping(source = "id", target = "id")
    @Mapping(source = "status", target = "status")
    @Mapping(source = "createdAt", target = "createdAt")
    CreateJobResponse toCreateJobResponse(Job job);

    // Job to GetJobByIdResponse
    @Mapping(source = "id", target = "id")
    @Mapping(source = "status", target = "status")
    @Mapping(source = "updatedAt", target = "updatedAt")
    GetJobByIdResponse toGetJobByIdResponse(Job job);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "status", target = "status")
    GetJobResultResponse toGetJobResultResponse(Job job);
}
