package com.jobportal.jobportal.service;

import com.jobportal.jobportal.model.Application;
import com.jobportal.jobportal.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository repo;

    public String apply(Application app) {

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

    public List<Application> getByEmail(String email) {
        return repo.findByUserEmail(email);
    }
}