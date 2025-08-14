package com.app.todoapp.controller;

import com.app.todoapp.models.Task;
import com.app.todoapp.services.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
//@RequestMapping("/tasks")
public class TaskController
{
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public String getTask(Model model)
    {
        List<Task> tasks = taskService.getAllTasks();
        model.addAttribute("tasks",tasks);
        return "tasks"; // will look for task html template
    }

    @PostMapping
    public String createTask(@RequestParam String title)
    {
        taskService.createTask(title);  // title should be same in html
        return "redirect:/"; // will look for task html template
    }


    @GetMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id) // path variable tells to look into path id
    {
       taskService.deleteTask(id);
        return "redirect:/"; // will look for task html template
    }

    @GetMapping("/{id}/toggle")
    public String toggleTask(@PathVariable Long id) // path variable tells to look into path id
    {
        taskService.toggleTask(id);
        return "redirect:/"; // will look for task html template
    }


}
