package com.aeinae.taskmanager.controller;

import androidx.core.app.ActivityCompat;

import com.aeinae.taskmanager.models.Task;
import com.aeinae.taskmanager.repository.TaskRepository;
import com.aeinae.taskmanager.utils.Priority;

import java.util.List;

public class TaskController {
    TaskRepository repo;
    public TaskController(){
        this.repo = new TaskRepository();
    }
    public void addTask(String title, String desc, Priority priority){
        repo.addTask(title, desc, priority);
    }
    public List<Task> getAllTasks(){
        return repo.getAllTasks();
    }
    public void toggleTask(int id){
        repo.toggleTask(id);
    }
    public void deleteTask(int id){
        repo.deleteTask(id);
    }
    public List<Task> filterByPriority(Priority priority){
        return repo.filterByPriority(priority);
    }
    public int getCompletedCount(){
        return repo.getCompletedCount();
    }
    public int getPendingCount(){
        return repo.getPendingCount();
    }
}
