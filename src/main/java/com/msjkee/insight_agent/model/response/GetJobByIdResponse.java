package com.msjkee.insight_agent.model.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.msjkee.insight_agent.entity.JobStatus;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDateTime;
import java.util.UUID;

public record GetJobByIdResponse(
    UUID id,

    JobStatus status,

    @PositiveOrZero
    Integer progress,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yyyy HH:mm")
    LocalDateTime updatedAt
) {

}
