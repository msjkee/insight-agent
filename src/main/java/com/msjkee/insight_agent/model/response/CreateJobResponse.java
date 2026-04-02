package com.msjkee.insight_agent.model.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.msjkee.insight_agent.entity.JobStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record CreateJobResponse(
        UUID id,

        JobStatus status,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yyyy HH:mm")
        LocalDateTime createdAt
) {

}
