package com.gokul.jobtracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gokul.jobtracker.entity.Application;
import java.util.List;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

 public interface ApplicationRepository
        extends JpaRepository<Application, Long>,
                JpaSpecificationExecutor<Application>  {

    List<Application> findByCompanyName(String companyName);

    List<Application> findByStatus(String status);

    List<Application> findByJobRole(String jobRole);

    long countByStatus(String status);
}
