package com.gokul.jobtracker.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gokul.jobtracker.entity.Application;
import com.gokul.jobtracker.exception.ResourceNotFoundException;
import com.gokul.jobtracker.repository.ApplicationRepository;

import com.gokul.jobtracker.dto.DashboardResponse;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import com.gokul.jobtracker.specification.ApplicationSpecification;

@Service
public class ApplicationService {
    public List<Application> searchApplications(
        String company,
        String status,
        String jobRole) {

    Specification<Application> specification =

            Specification.where(ApplicationSpecification.hasCompany(company))
                    .and(ApplicationSpecification.hasStatus(status))
                    .and(ApplicationSpecification.hasJobRole(jobRole));

    return repository.findAll(specification);
}

    private static final Logger logger =
        LoggerFactory.getLogger(ApplicationService.class);
    @Autowired
    private ApplicationRepository repository;

    public Application saveApplication(Application application) {
         logger.info("Saving Application for Company : {}",
            application.getCompanyName());
        return repository.save(application);
    }

    public List<Application> getAllApplications() {
        logger.info("Fetching all applications");
        return repository.findAll();
    }

    public Application getApplicationById(Long id) {

    return repository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Application not found with id : " + id));
}
    

    public Application updateApplication(Long id, Application application) {
        logger.info("Updating application with id : {}", id);

        Application existingApplication = repository.findById(id).orElse(null);

        if (existingApplication != null) {
            existingApplication.setCompanyName(application.getCompanyName());
            existingApplication.setJobRole(application.getJobRole());
            existingApplication.setApplicationDate(application.getApplicationDate());
            existingApplication.setStatus(application.getStatus());

            return repository.save(existingApplication);
        }

        return null;
    }

    public String deleteApplication(Long id) {
        logger.warn("Deleting application with id : {}", id);
        repository.deleteById(id);
        return "Application Deleted Successfully";
    }
    public List<Application> getApplicationsByCompanyName(String companyName) {
    return repository.findByCompanyName(companyName);
}
public List<Application> getApplicationsByStatus(String status) {
    return repository.findByStatus(status);
}
public List<Application> getApplicationsByJobRole(String jobRole) {
    return repository.findByJobRole( jobRole);
}
public DashboardResponse getDashboard() {

    DashboardResponse dashboard = new DashboardResponse();

    dashboard.setTotalApplications(repository.count());

    dashboard.setApplied(repository.countByStatus("Applied"));

    dashboard.setInterview(repository.countByStatus("Interview"));

    dashboard.setRejected(repository.countByStatus("Rejected"));

    dashboard.setOffer(repository.countByStatus("Offer"));

    return dashboard;
}
public Page<Application> getApplicationsWithPagination(
        int page,
        int size,
        String sortField,
        String sortDirection) {

    Sort sort = sortDirection.equalsIgnoreCase("desc")
            ? Sort.by(sortField).descending()
            : Sort.by(sortField).ascending();

    Pageable pageable = PageRequest.of(page, size, sort);

    return repository.findAll(pageable);
}
}
