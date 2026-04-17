package com.jobportal.jobportal.service;

import com.jobportal.jobportal.model.Job;
import com.jobportal.jobportal.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job addJob(Job job) {
        return jobRepository.save(job);
    }

    public Job updateJob(int id, Job job) {
        job.setId(id);
        return jobRepository.save(job);
    }

    public void deleteJob(int id) {
        jobRepository.deleteById(id);
    }

    public List<Job> getByLocation(String location) {
        return jobRepository.findByLocationIgnoreCase(location);
    }

    public List<Job> getByCompany(String company) {
        return jobRepository.findByCompanyIgnoreCase(company);
    }

    public List<Job> getByMinSalary(double salary) {
        return jobRepository.findBySalaryGreaterThanEqual(salary);
    }

    public List<Job> sortBySalary() {
        return jobRepository.findAllByOrderBySalaryDesc();
    }

    // 🔥 RECOMMENDATION
    public List<Job> getRecommendedJobs(String skill) {
        return jobRepository.findBySkillsContainingIgnoreCase(skill);
    }
}