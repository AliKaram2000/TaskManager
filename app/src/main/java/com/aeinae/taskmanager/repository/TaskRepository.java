package com.aeinae.taskmanager.repository;

import com.aeinae.taskmanager.models.Task;
import com.aeinae.taskmanager.service.TaskService;
import com.aeinae.taskmanager.utils.Priority;

import java.util.ArrayList;
import java.util.List;

public class TaskRepository {

    TaskService service;
    public TaskRepository(){
        service = TaskService.getInstance();
    }
    public void addTask(String title, String desc, Priority priority){
        service.addTask(title, desc, priority);
    }
    public List<Task> getAllTasks(){
        return service.getAllTasks();
    }
    public void toggleTask(int id){
        service.toggleTask(id);
    }
    public void deleteTask(int id){
        service.deleteTask(id);
    }
    public List<Task> filterByPriority(Priority priority){
        return service.filterByPriority(priority);
    }
    public int getCompletedCount(){
        return service.getCompletedCount();
    }
    public int getPendingCount(){
        return service.getPendingCount();
    }
}
