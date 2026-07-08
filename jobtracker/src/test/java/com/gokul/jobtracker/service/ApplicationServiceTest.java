package com.gokul.jobtracker.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.gokul.jobtracker.entity.Application;
import com.gokul.jobtracker.exception.ResourceNotFoundException;
import com.gokul.jobtracker.repository.ApplicationRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.List;
import java.util.Optional;
public class ApplicationServiceTest {

    @Mock
    private ApplicationRepository repository;

    @InjectMocks
    private ApplicationService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    @Test
void testGetAllApplications() {

    // Arrange
    Application app1 = new Application();
    app1.setCompanyName("Google");

    Application app2 = new Application();
    app2.setCompanyName("Amazon");

    List<Application> applications = List.of(app1, app2);

    when(repository.findAll()).thenReturn(applications);

    // Act
    List<Application> result = service.getAllApplications();

    // Assert
    assertEquals(2, result.size());
    assertEquals("Google", result.get(0).getCompanyName());
    assertEquals("Amazon", result.get(1).getCompanyName());

    verify(repository).findAll();
}
    @Test
void testDeleteApplication() {

    // Arrange
    Long id = 1L;

    // Act
    String result = service.deleteApplication(id);

    // Assert
    assertEquals("Application Deleted Successfully", result);

    verify(repository).deleteById(id);
}
    @Test
void testUpdateApplication() {

    // Arrange
    Long id = 1L;

    Application existingApplication = new Application();
    existingApplication.setCompanyName("Google");
    existingApplication.setJobRole("Java Developer");
    existingApplication.setStatus("Applied");

    Application updatedApplication = new Application();
    updatedApplication.setCompanyName("Microsoft");
    updatedApplication.setJobRole("Backend Developer");
    updatedApplication.setStatus("Interview");

    when(repository.findById(id))
            .thenReturn(Optional.of(existingApplication));

    when(repository.save(existingApplication))
            .thenReturn(existingApplication);

    // Act
    Application result = service.updateApplication(id, updatedApplication);

    // Assert
    assertEquals("Microsoft", result.getCompanyName());
    assertEquals("Backend Developer", result.getJobRole());
    assertEquals("Interview", result.getStatus());

    verify(repository).findById(id);
    verify(repository).save(existingApplication);
}
@Test
void testGetApplicationById_NotFound() {

    // Arrange
    Long id = 999L;

    when(repository.findById(id))
            .thenReturn(Optional.empty());

    // Act & Assert
    ResourceNotFoundException exception =
            assertThrows(
                    ResourceNotFoundException.class,
                    () -> service.getApplicationById(id));

    assertEquals(
            "Application not found with id : 999",
            exception.getMessage());

    verify(repository).findById(id);
}
}
