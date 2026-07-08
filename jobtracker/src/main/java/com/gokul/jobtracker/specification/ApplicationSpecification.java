package com.gokul.jobtracker.specification;

import org.springframework.data.jpa.domain.Specification;

import com.gokul.jobtracker.entity.Application;

public class ApplicationSpecification {

    public static Specification<Application> hasCompany(String company) {

        return (root, query, cb) ->

                company == null || company.isBlank()
                        ? cb.conjunction()
                        : cb.equal(root.get("companyName"), company);
    }

    public static Specification<Application> hasStatus(String status) {

        return (root, query, cb) ->

                status == null || status.isBlank()
                        ? cb.conjunction()
                        : cb.equal(root.get("status"), status);
    }

    public static Specification<Application> hasJobRole(String jobRole) {

        return (root, query, cb) ->

                jobRole == null || jobRole.isBlank()
                        ? cb.conjunction()
                        : cb.equal(root.get("jobRole"), jobRole);
    }

}