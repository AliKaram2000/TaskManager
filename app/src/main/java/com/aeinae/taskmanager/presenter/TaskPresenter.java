package com.aeinae.taskmanager.presenter;

import com.aeinae.taskmanager.models.Task;
import com.aeinae.taskmanager.repository.TaskRepository;
import com.aeinae.taskmanager.utils.Priority;
import com.aeinae.taskmanager.view.TaskView;
import java.util.List;
public class TaskPresenter {
    TaskView view;
    TaskRepository repo;
    public TaskPresenter(TaskView view){
        this.view = view;
        repo = new TaskRepository();
    }
    public void addTask(String title, String desc, Priority priority){
        repo.addTask(title, desc, priority);
        view.clearFields();
        view.displayAllTasks(repo.getAllTasks());
        view.updateStates(repo.getAllTasks().size(), repo.getCompletedCount(), repo.getPendingCount());
    }
    public void displayAllTasks(){
        view.displayAllTasks(repo.getAllTasks());
    }
    public void toggleTask(String id){
        if (id.isEmpty()) return;
        int index = Integer.parseInt(id) - 1;
        if (index < 0 || index >= repo.getAllTasks().size()) return;
        repo.toggleTask(index);
        view.displayAllTasks(repo.getAllTasks());
        view.updateStates(repo.getAllTasks().size(), repo.getCompletedCount(), repo.getPendingCount());
    }
    public void deleteTask(String id){
        if (id.isEmpty()) return;
        int index = Integer.parseInt(id) - 1;
        if (index < 0 || index >= repo.getAllTasks().size()) return;
        repo.deleteTask(index);
        view.displayAllTasks(repo.getAllTasks());
        view.updateStates(repo.getAllTasks().size(), repo.getCompletedCount(), repo.getPendingCount());
    }
    public void filterByPriority(Priority priority){
        List<Task> filtered = repo.filterByPriority(priority);
        view.displayAllTasks(filtered);
    }
}
