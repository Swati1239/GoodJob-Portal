package com.jobportal.jobportal.controller;

import com.jobportal.jobportal.model.Application;
import com.jobportal.jobportal.repository.ApplicationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class ApplicationController {

    @Autowired
    private ApplicationRepository repo;

    // APPLY JOB
    @PostMapping("/apply")
    public String applyJob(@RequestBody Application app) {

        List<Application> existing = repo.findByUserEmail(app.getUserEmail());

        for (Application a : existing) {
            if (a.getJobId() == app.getJobId()) {
                return "Already Applied";
            }
        }

        app.setStatus("APPLIED");
        repo.save(app);
        return "Applied successfully";
    }

    // GET APPLICATIONS
    @GetMapping("/applications/{email}")
    public List<Application> getApps(@PathVariable String email) {
        return repo.findByUserEmail(email);
    }
}