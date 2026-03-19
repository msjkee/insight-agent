package com.msjkee.insight_agent.service;

import com.msjkee.insight_agent.entity.Job;
import com.msjkee.insight_agent.entity.JobStatus;
import com.msjkee.insight_agent.mapper.JobMapper;
import com.msjkee.insight_agent.model.CreateJobResponse;
import com.msjkee.insight_agent.repository.JobRepository;
import org.springframework.stereotype.Service;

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
}
