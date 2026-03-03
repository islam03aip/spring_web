package com.springapp.springapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class JobController {
    private final JobService jobService;

    public JobController(JobService jobService){
        this.jobService = jobService;
    }

    @GetMapping
    public List<Job> getJobs(){
        return jobService.getJobs();
    }

    @GetMapping("/id={id}")
    public Job getJobById(@PathVariable("id") Long id){
        return jobService.getJobById(id);
    }
}

