package org.app.todo.controller;

import org.app.todo.entity.Task;
import org.app.todo.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@CrossOrigin("*")
public class TaskController {
    public final TaskService service;

    public TaskController(TaskService service){
        this.service=service;
    }

    @GetMapping
    public List<Task> getAll(){
        return service.getAllTasks() ;
    }

    @GetMapping("/{id}")
    public Task getOne(@PathVariable Long id){
        return service.getTaskById(id);
    }

    @PostMapping
    public Task create(@RequestBody Task task){
        return service.createTask(task);
    }

    @PutMapping("/{id}")
    public Task update(@RequestBody Task task,@PathVariable Long id){
        return service.updateTask(task,id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.deleteTask(id);
    }


}
