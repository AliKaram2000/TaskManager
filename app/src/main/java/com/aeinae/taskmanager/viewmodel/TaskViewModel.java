package com.aeinae.taskmanager.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.aeinae.taskmanager.models.Task;
import com.aeinae.taskmanager.repository.TaskRepository;
import com.aeinae.taskmanager.utils.Priority;

import java.util.List;

public class TaskViewModel extends ViewModel {
    private TaskRepository repo;
    private MutableLiveData<List<Task>> tasks;
    private MutableLiveData<Integer> total, completed, pending;
    public TaskViewModel(){
        this.repo = new TaskRepository();
        this.tasks = new MutableLiveData<>(repo.getAllTasks());
        this.total = new MutableLiveData<>(repo.getAllTasks().size());
        this.completed = new MutableLiveData<>(repo.getCompletedCount());
        this.pending = new MutableLiveData<>(repo.getPendingCount());
    }
    public LiveData<List<Task>> getAllTasks(){
        return tasks;
    }
    public LiveData<Integer> getTotal() {
        return total;
    }
    public LiveData<Integer> getCompleted() {
        return completed;
    }
    public LiveData<Integer> getPending() {
        return pending;
    }
    public void addTask(String title, String desc, Priority priority){
        repo.addTask(title, desc, priority);
        tasks.setValue(repo.getAllTasks());
        total.setValue(repo.getAllTasks().size());
        completed.setValue(repo.getCompletedCount());
        pending.setValue(repo.getPendingCount());
    }
    public void toggleTask(String id){
        if (id.isEmpty()) return;
        int index = Integer.parseInt(id) - 1;
        if (index < 0 || index >= repo.getAllTasks().size()) return;
        repo.toggleTask(index);
        tasks.setValue(repo.getAllTasks());
        completed.setValue(repo.getCompletedCount());
        pending.setValue(repo.getPendingCount());
    }
    public void deleteTask(String id){
        if (id.isEmpty()) return;
        int index = Integer.parseInt(id) - 1;
        if (index < 0 || index >= repo.getAllTasks().size()) return;
        repo.deleteTask(index);
        tasks.setValue(repo.getAllTasks());
        total.setValue(repo.getAllTasks().size());
        completed.setValue(repo.getCompletedCount());
        pending.setValue(repo.getPendingCount());
    }
    public void filterByPriority(Priority priority){
        List<Task> filtered = repo.filterByPriority(priority);
        tasks.setValue(filtered);
        total.setValue(repo.getAllTasks().size());
        completed.setValue(repo.getCompletedCount());
        pending.setValue(repo.getPendingCount());
    }
    public void showTasks(){
        tasks.setValue(repo.getAllTasks());
    }
}
