package jar.controller;

import jar.model.Job;
import jar.model.JobApplication;
import jar.repository.JobApplicationRepository;
import jar.repository.JobRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*")
public class JobController {

    private final JobRepository jobRepository;
    private final JobApplicationRepository applicationRepository;

    public JobController(JobRepository jobRepository, JobApplicationRepository applicationRepository) {
        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
    }

    @GetMapping
    public List<Job> getJobs(@RequestParam(required = false) String search) {
        if (search != null && !search.trim().isEmpty()) {
            return jobRepository.findByTitleContainingIgnoreCaseOrLocationContainingIgnoreCase(search, search);
        }
        return jobRepository.findAll();
    }

    @PostMapping
    public Job createJob(@RequestBody Job job) {
        return jobRepository.save(job);
    }

    // Candidate job apply karega
    @PostMapping("/apply")
    public ResponseEntity<String> applyForJob(@RequestBody JobApplication application) {
        applicationRepository.save(application);
        return ResponseEntity.ok("Application submitted successfully!");
    }
}