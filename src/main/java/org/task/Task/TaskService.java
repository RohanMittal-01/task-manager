package org.task.Task;

import lombok.NoArgsConstructor;

import java.util.concurrent.ConcurrentHashMap;

public class TaskService {
    ConcurrentHashMap<String, Task> holder;

    public TaskService() {
        this.holder = new ConcurrentHashMap<>();
    }

    public Task getTaskById(String taskId) {
        return this.holder.getOrDefault(taskId, null);
    }

    public void createTask(Task task) {
        this.holder.put(task.id, task);
    }
}
