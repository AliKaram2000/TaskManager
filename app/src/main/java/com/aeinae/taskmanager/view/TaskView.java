package com.aeinae.taskmanager.view;

import com.aeinae.taskmanager.models.Task;
import com.aeinae.taskmanager.utils.Priority;

import java.util.List;

public interface TaskView {
    void displayAllTasks(List<Task> tasks);
    void clearFields();
    void updateStates(int total, int completed, int pending);
    void showError(String message);
}
