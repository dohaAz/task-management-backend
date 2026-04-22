package org.app.todo.service;

import org.app.todo.entity.Task;
import org.app.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repo;

    public TaskService(TaskRepository repo){
        this.repo=repo;
    }

    //getAll
    public List<Task> getAllTasks(){
        return repo.findAll();
    }
    //getOneTaskById
    public Task getTaskById(Long id){
        return repo.findById(id).orElseThrow(()-> new RuntimeException("Task not found"));
    }
    //create
    public Task createTask(Task task){
        return repo.save(task);
    }
    //update
    public Task updateTask(Task newTask,Long id){
        Task task=getTaskById(id);

        task.setTitle(newTask.getTitle());
        task.setDescription(newTask.getDescription());
        task.setDueDate(newTask.getDueDate());
        task.setPriority(newTask.getPriority());
        task.setStatus(newTask.getStatus());
        return repo.save(task);
    }
    //delete
    public void deleteTask(Long id){
        repo.deleteById(id);
    }


}
