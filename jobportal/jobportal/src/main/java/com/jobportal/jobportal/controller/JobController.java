package com.jobportal.jobportal.controller;

import com.jobportal.jobportal.model.Job;
import com.jobportal.jobportal.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class JobController {

    @Autowired
    private JobService jobService;

    @GetMapping("/jobs")
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }

    @PostMapping("/jobs")
    public Job addJob(@RequestBody Job job) {
        return jobService.addJob(job);
    }

    @PutMapping("/jobs/{id}")
    public Job updateJob(@PathVariable int id, @RequestBody Job job) {
        return jobService.updateJob(id, job);
    }

    @DeleteMapping("/jobs/{id}")
    public void deleteJob(@PathVariable int id) {
        jobService.deleteJob(id);
    }

    @GetMapping("/jobs/location/{location}")
    public List<Job> byLocation(@PathVariable String location) {
        return jobService.getByLocation(location);
    }

    @GetMapping("/jobs/company/{company}")
    public List<Job> byCompany(@PathVariable String company) {
        return jobService.getByCompany(company);
    }

    @GetMapping("/jobs/salary/{salary}")
    public List<Job> bySalary(@PathVariable double salary) {
        return jobService.getByMinSalary(salary);
    }

    @GetMapping("/jobs/sort/salary")
    public List<Job> sortSalary() {
        return jobService.sortBySalary();
    }

    // 🔥 NEW API
    @GetMapping("/jobs/recommend/{skill}")
    public List<Job> recommendJobs(@PathVariable String skill) {
        return jobService.getRecommendedJobs(skill);
    }
}