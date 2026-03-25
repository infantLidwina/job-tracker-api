package com.example.jobtracker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.jobtracker.model.Job;
import com.example.jobtracker.repository.JobRepository;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private final JobRepository jobRepository;

    public JobController(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @PostMapping
    public Job addJob(@RequestBody Job job) {
        return jobRepository.save(job);
    }

    @GetMapping
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @PutMapping("/{id}")
public Job updateJob(@PathVariable Long id, @RequestBody Job updatedJob) {
    Job job = jobRepository.findById(id).orElseThrow();

    job.setCompanyName(updatedJob.getCompanyName());
    job.setRole(updatedJob.getRole());
    job.setStatus(updatedJob.getStatus());
    job.setLocation(updatedJob.getLocation());

    return jobRepository.save(job);
}

@DeleteMapping("/{id}")
public String deleteJob(@PathVariable Long id) {
    jobRepository.deleteById(id);
    return "Job deleted successfully";
}

@GetMapping("/status/{applied}")
public List<Job> getJobsByStatus(@PathVariable String status) {
    return jobRepository.findAll()
        .stream()
        .filter(job -> job.getStatus().equalsIgnoreCase(status))
        .toList();
}
}