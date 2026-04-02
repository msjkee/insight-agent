package com.msjkee.insight_agent.model.response;

import com.msjkee.insight_agent.entity.JobStatus;
import com.msjkee.insight_agent.model.NoteDTO;

import java.util.List;
import java.util.UUID;

public record GetJobResultResponse(
    UUID id,
    JobStatus status,
    String tldr,
    List<String> keypoints,
    List<NoteDTO> timestamps,
    List<String> actionItems
) {

}
