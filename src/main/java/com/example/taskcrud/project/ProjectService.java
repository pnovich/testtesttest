package com.example.taskcrud.project;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public List<Project> findAll() {
        return projectRepository.findAll();
    }

    public Project findById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found"));
    }

    public Project create(Project project) {
        return projectRepository.save(project);
    }

    /**
     * Deliberate N+1 example: one query loads all projects, then one lazy query
     * is executed for tasks of every project. Check Hibernate SQL logs to see it.
     */
    @Transactional(readOnly = true)
    public List<ProjectSummary> findAllWithNPlusOneProblem() {
        return projectRepository.findAll().stream()
                .map(project -> new ProjectSummary(
                        project.getId(), project.getName(), project.getOwner(), project.getTasks().size()))
                .toList();
    }
}
