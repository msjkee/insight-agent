package com.msjkee.insight_agent.model.request;

import jakarta.validation.constraints.NotBlank;

public record CreateJobRequest(
        @NotBlank
        String url
) {

}
