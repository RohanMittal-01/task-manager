package org.task.Task;


import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.UUID;

public class TaskManager {
    private final TaskService taskService;
    private String userId;
    PriorityQueue<TaskEntry> priorityTasks;

    public TaskManager(String userId, TaskService taskService) {
        this.userId = userId;
        priorityTasks = new PriorityQueue<>(Comparator.comparingInt(TaskEntry::priority));
        this.taskService = taskService;
    }

    public Task getTopTask() {
        Task topTask = null;
        if(!this.priorityTasks.isEmpty()) {
            String topTaskId = this.priorityTasks.peek().taskId;
            topTask = this.taskService.getTaskById(topTaskId);
        }
        return topTask;
    }

    public Task addTask(String name, Integer priority) {
        Task task = new Task(UUID.randomUUID().toString(), name, priority);
        this.taskService.createTask(task);
        this.priorityTasks.add(new TaskEntry(priority, task.id));
        return this.getTopTask();
    }

    public record TaskEntry(int priority, String taskId) {}
}
