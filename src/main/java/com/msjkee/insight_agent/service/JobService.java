package com.msjkee.insight_agent.service;

import com.msjkee.insight_agent.entity.Job;
import com.msjkee.insight_agent.entity.JobStatus;
import com.msjkee.insight_agent.exception.JobNotReadyException;
import com.msjkee.insight_agent.mapper.JobMapper;
import com.msjkee.insight_agent.model.response.CreateJobResponse;
import com.msjkee.insight_agent.model.response.GetJobByIdResponse;
import com.msjkee.insight_agent.model.response.GetJobResultResponse;
import com.msjkee.insight_agent.repository.JobRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class JobService {
    private final JobRepository jobRepository;
    private final JobMapper jobMapper;
    public JobService(JobRepository jobRepository, JobMapper jobMapper) {
        this.jobRepository = jobRepository;
        this.jobMapper = jobMapper;
    }

    public CreateJobResponse createJob(String url) {
        Job newJob = new Job();
        newJob.setUrl(url);
        newJob.setStatus(JobStatus.PENDING);

        jobRepository.save(newJob);

        return jobMapper.toCreateJobResponse(newJob);
    }

    public GetJobByIdResponse getJobById(UUID id) {
        Job found = jobRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Job Not Found"));

        return jobMapper.toGetJobByIdResponse(found);
    }

    public GetJobResultResponse getJobResult(UUID id) {
        Job found = jobRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Job Not Found"));

        if (found.getStatus() != JobStatus.DONE) {
            throw new JobNotReadyException("Job Not Ready Yet");
        }

        return jobMapper.toGetJobResultResponse(found);
    }
}
