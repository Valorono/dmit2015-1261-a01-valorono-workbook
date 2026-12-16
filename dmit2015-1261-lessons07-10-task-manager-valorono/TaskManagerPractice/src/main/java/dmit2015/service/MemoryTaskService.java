package dmit2015.service;

import dmit2015.model.Task;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;
import net.datafaker.Faker;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Named("memoryTaskService")
@ApplicationScoped
public class MemoryTaskService implements TaskService{

    private final List<Task> tasks = new ArrayList<>();

    @PostConstruct
    void init() {
        // Generates 32 fake tasks (no description, priority set to false)
        var faker = new Faker();
        for (int count = 1; count <= 32; count++) {
            Task currentTask = Task.of(faker);
            createTask(currentTask);
        }
    }

    @Override
    public Task createTask(Task task) {
        // generates a random task ID for tasks created manually
        if (task.getId() == null) {
            task.setId(UUID.randomUUID().toString());
        }

        tasks.add(task);
        return task;
    }

    @Override
    public Optional<Task> getTaskById(String id) {
        return tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<Task> getAllTasks() {
        return tasks;
    }

    @Override
    public Task updateTask(Task task) {
        return task;
    }

    @Override
    public void deleteTaskById(String id) {
        Optional<Task> possibleTask = getTaskById(id);
        if (possibleTask.isPresent()) {
            Task existingTask = possibleTask.orElseThrow();
            tasks.remove(existingTask);
        }

    }
}
