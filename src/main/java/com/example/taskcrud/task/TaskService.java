package com.example.taskcrud.task;

import com.example.taskcrud.project.Project;
import com.example.taskcrud.project.ProjectRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final TaskCommentRepository commentRepository;

    public TaskService(TaskRepository taskRepository, ProjectRepository projectRepository,
                       TaskCommentRepository commentRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.commentRepository = commentRepository;
    }

    public List<Task> findAll() { return taskRepository.findAll(); }
    public Task findById(Long id) { return getTask(id); }
    public Task create(Task task) { return taskRepository.save(task); }

    @Transactional
    public Task update(Long id, Task request) {
        Task task = getTask(id);
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(request.isCompleted());
        return task;
    }

    public void delete(Long id) { taskRepository.delete(getTask(id)); }

    @Transactional
    public Task assignToProject(Long taskId, Long projectId) {
        Task task = getTask(taskId);
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found"));
        task.setProject(project);
        return task;
    }

    public List<TaskComment> comments(Long taskId) {
        getTask(taskId);
        return commentRepository.findAllByTaskId(taskId);
    }

    public TaskComment addComment(Long taskId, TaskComment comment) {
        return commentRepository.save(new TaskComment(comment.getAuthor(), comment.getText(), getTask(taskId)));
    }

    private Task getTask(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
    }
}
