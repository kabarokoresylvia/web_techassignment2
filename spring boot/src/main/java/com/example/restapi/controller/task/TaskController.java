package com.example.restapi.controller.task;

import com.example.restapi.model.task.Task;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private List<Task> tasks = new ArrayList<>();
    private Long nextId = 1L;

    public TaskController() {
        initializeSampleTasks();
    }

    private void initializeSampleTasks() {
        tasks.add(new Task(nextId++, "Complete project documentation", "Write comprehensive documentation for the REST API project", false, "HIGH", "2024-02-10"));
        tasks.add(new Task(nextId++, "Review pull requests", "Review and approve pending pull requests", true, "MEDIUM", "2024-02-05"));
        tasks.add(new Task(nextId++, "Update dependencies", "Update project dependencies to latest versions", false, "LOW", "2024-02-15"));
        tasks.add(new Task(nextId++, "Fix bug in authentication", "Resolve authentication issue reported by QA team", true, "HIGH", "2024-02-03"));
        tasks.add(new Task(nextId++, "Prepare presentation", "Prepare slides for team meeting", false, "MEDIUM", "2024-02-08"));
        tasks.add(new Task(nextId++, "Code review", "Review code changes from team members", false, "MEDIUM", "2024-02-06"));
        tasks.add(new Task(nextId++, "Database optimization", "Optimize database queries for better performance", false, "HIGH", "2024-02-12"));
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long taskId) {
        Optional<Task> task = tasks.stream()
                .filter(t -> t.getTaskId().equals(taskId))
                .findFirst();
        
        return task.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/status")
    public ResponseEntity<List<Task>> getTasksByStatus(@RequestParam boolean completed) {
        List<Task> filteredTasks = tasks.stream()
                .filter(task -> task.isCompleted() == completed)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(filteredTasks);
    }

    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<Task>> getTasksByPriority(@PathVariable String priority) {
        List<Task> filteredTasks = tasks.stream()
                .filter(task -> task.getPriority().equalsIgnoreCase(priority))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(filteredTasks);
    }

    @PostMapping
    public ResponseEntity<Task> createNewTask(@RequestBody Task task) {
        task.setTaskId(nextId++);
        tasks.add(task);
        return new ResponseEntity<>(task, HttpStatus.CREATED);
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<Task> updateTask(@PathVariable Long taskId, @RequestBody Task updatedTask) {
        Optional<Task> existingTask = tasks.stream()
                .filter(t -> t.getTaskId().equals(taskId))
                .findFirst();
        
        if (existingTask.isPresent()) {
            Task task = existingTask.get();
            task.setTitle(updatedTask.getTitle());
            task.setDescription(updatedTask.getDescription());
            task.setCompleted(updatedTask.isCompleted());
            task.setPriority(updatedTask.getPriority());
            task.setDueDate(updatedTask.getDueDate());
            
            return ResponseEntity.ok(task);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{taskId}/complete")
    public ResponseEntity<Task> markTaskAsCompleted(@PathVariable Long taskId) {
        Optional<Task> existingTask = tasks.stream()
                .filter(t -> t.getTaskId().equals(taskId))
                .findFirst();
        
        if (existingTask.isPresent()) {
            Task task = existingTask.get();
            task.setCompleted(true);
            return ResponseEntity.ok(task);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long taskId) {
        boolean removed = tasks.removeIf(task -> task.getTaskId().equals(taskId));
        
        if (removed) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
