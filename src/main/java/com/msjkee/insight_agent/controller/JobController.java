package com.msjkee.insight_agent.controller;

import com.msjkee.insight_agent.model.request.CreateJobRequest;
import com.msjkee.insight_agent.model.response.CreateJobResponse;
import com.msjkee.insight_agent.model.response.GetJobByIdResponse;
import com.msjkee.insight_agent.model.response.GetJobResultResponse;
import com.msjkee.insight_agent.service.JobService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class JobController {
    private final JobService jobService;
    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping("/jobs")
    public ResponseEntity<CreateJobResponse> createJob(@Valid @RequestBody CreateJobRequest urlRequest) {
        return new ResponseEntity<>(jobService.createJob(urlRequest.url()), HttpStatus.ACCEPTED);
    }

    // Getting Status (progress)
    @GetMapping("/jobs/{id}")
    public ResponseEntity<GetJobByIdResponse> getJobById(@PathVariable UUID id) {
        return new ResponseEntity<>(jobService.getJobById(id), HttpStatus.OK);
    }

    // Getting Notes (when ready)
    @GetMapping("/jobs/{id}/result")
    public ResponseEntity<GetJobResultResponse> getJobResult(@PathVariable UUID id) {
        return new ResponseEntity<>(jobService.getJobResult(id), HttpStatus.OK);
    }
}
