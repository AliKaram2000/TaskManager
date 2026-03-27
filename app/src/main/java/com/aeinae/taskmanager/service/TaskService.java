package com.aeinae.taskmanager.service;

import com.aeinae.taskmanager.models.Task;
import com.aeinae.taskmanager.utils.Priority;

import java.util.ArrayList;
import java.util.List;

public class TaskService {
    private List<Task> tasks;
    private static TaskService instance;
    private TaskService(){
        tasks = new ArrayList<>();
    }
    public static TaskService getInstance(){
        if(instance == null){
            instance = new TaskService();
        }
        return instance;
    }
    public void addTask(String title, String desc, Priority priority) {
        tasks.add(new Task(title, desc, priority));
    }


    public List<Task> getAllTasks() {
        List<Task> tasksCopy = new ArrayList<>(tasks);
        return tasksCopy;
    }


    public void toggleTask(int id) {
        tasks.get(id).toggleComplete();
    }


    public void deleteTask(int id) {
        tasks.remove(id);
    }


    public List<Task> filterByPriority(Priority priority) {
        List<Task> priorityTasks = new ArrayList<>();
        for (Task task: tasks){
            if(task.getPriority() == priority){priorityTasks.add(task);}
        }
        return priorityTasks;
    }


    public int getCompletedCount() {
        int completedCount = 0;
        for (Task task: tasks){
            if(task.isCompleted()){completedCount++;}
        }
        return completedCount;
    }
    public int getPendingCount() {
        int pendingCount = 0;
        for (Task task: tasks){
            if(!task.isCompleted()){pendingCount++;}
        }
        return pendingCount;
    }
}
