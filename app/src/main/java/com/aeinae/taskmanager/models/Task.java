package com.aeinae.taskmanager.models;

import com.aeinae.taskmanager.utils.Priority;

public class Task {
    private String id;
    private String title;
    private String description;
    private Priority priority;
    private boolean completed;

    public Task(String title, String description, Priority priority) {
        this.id = java.util.UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.completed = false;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Priority getPriority() { return priority; }
    public boolean isCompleted() { return completed; }

    public void toggleComplete() {
        this.completed = !this.completed;
    }

    @Override
    public String toString() {
        String status = completed ? "✓" : "✗";
        return "[" + status + "] [" + priority + "] " + title + ": " + description;
    }
}