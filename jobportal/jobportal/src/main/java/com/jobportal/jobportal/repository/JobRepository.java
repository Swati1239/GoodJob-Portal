package com.jobportal.jobportal.repository;

import com.jobportal.jobportal.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Integer> {

    List<Job> findByLocationIgnoreCase(String location);

    List<Job> findByCompanyIgnoreCase(String company);

    List<Job> findBySalaryGreaterThanEqual(double minSalary);

    List<Job> findAllByOrderBySalaryDesc();

    List<Job> findBySkillsContainingIgnoreCase(String skills);
}