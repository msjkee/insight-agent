package com.msjkee.insight_agent.repository;

import com.msjkee.insight_agent.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JobRepository extends JpaRepository<Job, UUID> {

}
