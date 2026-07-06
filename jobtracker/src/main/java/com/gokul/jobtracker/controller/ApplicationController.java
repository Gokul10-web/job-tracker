package com.gokul.jobtracker.controller;

import java.util.List;
import java.util.Optional;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.gokul.jobtracker.entity.Application;
import com.gokul.jobtracker.service.ApplicationService;

import com.gokul.jobtracker.dto.DashboardResponse;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
    name = "Job Tracker APIs",
    description = "REST APIs for managing job applications"
)
@RestController
@RequestMapping("/applications")
public class ApplicationController {


    @Autowired
    private ApplicationService service;

    // POST
    @PostMapping
    public Application addApplication(@Valid @RequestBody Application application) {
        return service.saveApplication(application);
    }

    // GET ALL
    @GetMapping
    public List<Application> getAllApplications() {
        return service.getAllApplications();
    }

    @GetMapping("/company/{companyName}")
public List<Application> getApplicationsByCompanyName(@PathVariable String companyName) {
    return service.getApplicationsByCompanyName(companyName);
}

@GetMapping("/status/{status}")
public List<Application> getApplicationsByStatus(@PathVariable String status) {
    return service.getApplicationsByStatus(status);
}

@GetMapping("/jobrole/{jobRole}")
public List<Application> getApplicationsByJobRole(@PathVariable String jobRole){
    return service.getApplicationsByJobRole(jobRole);
}

    @GetMapping("/{id}")
public Application getApplicationById(@PathVariable Long id) {
    return service.getApplicationById(id);
}

    // UPDATE
    @PutMapping("/{id}")
    public Application updateApplication(@PathVariable Long id,
                                         @Valid @RequestBody Application application) {
        return service.updateApplication(id, application);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteApplication(@PathVariable Long id) {
        return service.deleteApplication(id);
    }

    //DASHBOARD API
    @GetMapping("/dashboard")
public DashboardResponse getDashboard() {
    return service.getDashboard();
}

@GetMapping("/page")
public Page<Application> getApplications(

        @RequestParam(defaultValue = "0") int page,

        @RequestParam(defaultValue = "5") int size,

        @RequestParam(defaultValue = "companyName") String sort,

        @RequestParam(defaultValue = "asc") String direction) {

    return service.getApplicationsWithPagination(
            page,
            size,
            sort,
            direction);
}
}