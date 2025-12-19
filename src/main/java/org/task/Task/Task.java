package org.task.Task;

import lombok.Getter;

import java.time.ZonedDateTime;

public class Task {
    String id;
    @Getter
    String name;
    Integer priority;
    ZonedDateTime deadline;
    ZonedDateTime currentTime;

    Task(String id, String name, Integer priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
    }
}
