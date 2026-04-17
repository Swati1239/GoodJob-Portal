package com.jobportal.jobportal.repository;

import com.jobportal.jobportal.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {
    List<Application> findByUserEmail(String userEmail);
}