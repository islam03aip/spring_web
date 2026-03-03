package com.springapp.springapp;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class JobService {
    public List<Job> getJobs(){
        return List.of(
                new Job(
                        1L,
                        LocalDate.now(),
                        JobStatus.ACTIVE
                ),
                new Job(
                        1L,
                        LocalDate.now().minusDays(3),
                        JobStatus.NOT_ACTIVE
                )
        );
    }

    public Job getJobById(Long id){
        return new Job(
                id,
                LocalDate.now(),
                JobStatus.ACTIVE
        );
    }
}
