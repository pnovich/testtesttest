package com.example.taskcrud.config;

import com.example.taskcrud.project.Project;
import com.example.taskcrud.project.ProjectRepository;
import com.example.taskcrud.task.Task;
import com.example.taskcrud.task.TaskComment;
import com.example.taskcrud.task.TaskCommentRepository;
import com.example.taskcrud.task.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DemoDataInitializer {

    @Bean
    CommandLineRunner seedDatabase(ProjectRepository projectRepository, TaskRepository taskRepository,
                                   TaskCommentRepository commentRepository) {
        return args -> {
            if (projectRepository.count() > 0) return;

            Project website = projectRepository.save(new Project("Website refresh", "Olena"));
            Project mobile = projectRepository.save(new Project("Mobile app", "Andrii"));
            Project analytics = projectRepository.save(new Project("Analytics dashboard", "Maksym"));

            Task design = taskRepository.save(task("Design home page", "Prepare desktop and mobile layouts", website, false));
            Task api = taskRepository.save(task("Create API", "Implement REST endpoints", website, true));
            Task push = taskRepository.save(task("Push notifications", "Configure Firebase", mobile, false));
            Task charts = taskRepository.save(task("Add charts", "Build conversion charts", analytics, false));
            taskRepository.save(task("Export CSV", "Add report download", analytics, false));

            commentRepository.save(new TaskComment("Olena", "Please use the new brand palette.", design));
            commentRepository.save(new TaskComment("Andrii", "API contract is ready.", api));
            commentRepository.save(new TaskComment("Maksym", "First chart should show weekly data.", charts));
            commentRepository.save(new TaskComment("Maksym", "Add filters by date range.", charts));
        };
    }

    private Task task(String title, String description, Project project, boolean completed) {
        Task task = new Task(title, description, completed);
        task.setProject(project);
        return task;
    }
}
