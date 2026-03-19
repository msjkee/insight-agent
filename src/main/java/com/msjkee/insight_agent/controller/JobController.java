package com.msjkee.insight_agent.controller;

import com.msjkee.insight_agent.model.CreateJobRequest;
import com.msjkee.insight_agent.model.CreateJobResponse;
import com.msjkee.insight_agent.service.JobService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class JobController {
    private final JobService jobService;
    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping("/jobs")
    public ResponseEntity<CreateJobResponse> createJob(@Valid CreateJobRequest urlRequest) {
        return new ResponseEntity<>(jobService.createJob(urlRequest.url()), HttpStatus.ACCEPTED);
    }
}
