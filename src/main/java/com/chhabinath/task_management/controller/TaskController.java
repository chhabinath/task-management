package com.chhabinath.task_management.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.chhabinath.task_management.dto.TaskDto;
import com.chhabinath.task_management.entity.Task;
import com.chhabinath.task_management.entity.User;
import com.chhabinath.task_management.service.TaskService;

import jakarta.servlet.http.HttpSession;

@Controller
public class TaskController {

	private final TaskService taskService;

	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}

	@GetMapping("/tasks/add")
	public String showAddTask(HttpSession httpSession, Model model) {
		User user = (User) httpSession.getAttribute("user");

		if (user == null) {
			return "redirect:/login";
		}

		model.addAttribute("taskDto", new TaskDto());
		return "newtask";
	}

	// Handle form submission
	@PostMapping("/tasks/add")
	public String addTask(@ModelAttribute("taskDto") TaskDto taskDto, HttpSession httpSession, Model model) {

		User user = (User) httpSession.getAttribute("user");

		try {
			taskService.createTask(taskDto, httpSession);
			model.addAttribute("message", "Task created successfully!");
			List<Task> tasks = taskService.showAllTask(user.getEmail());

			model.addAttribute("tasks", tasks);
			return "display";
		} catch (Exception e) {
			model.addAttribute("error", e.getMessage());
			return "newtask";
		}
	}

	@GetMapping("/tasks")
	public String showAllTasks(HttpSession httpSession, Model model) {
		User user = (User) httpSession.getAttribute("user");

		if (user == null) {
			return "redirect:/login";
		}

		List<Task> tasks = taskService.showAllTask(user.getEmail());

		model.addAttribute("tasks", tasks);
		return "display";
	}

	@GetMapping("/tasks/delete/{id}")
	public String deleteTask(@PathVariable("id") Integer id, HttpSession httpSession) {
		User user = (User) httpSession.getAttribute("user");

		if (user == null) {
			return "redirect:/login";
		}

		taskService.deleteTask(id, user.getEmail());
		return "redirect:/tasks";
	}

	@GetMapping("/tasks/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        Task task = taskService.getTaskById(id);
        if (task == null) {
            return "redirect:/tasks"; // if not found, go back
        }
        TaskDto taskDto = new TaskDto();
        taskDto.setTitle(task.getTitle());
        taskDto.setDescription(task.getDescription());
        taskDto.setDeadline(task.getDeadline());
        taskDto.setStatus(task.getStatus());

        model.addAttribute("task", task);
        model.addAttribute("taskDto", taskDto);
        return "edit_task";  // Thymeleaf template
    }

    @PostMapping("/tasks/edit/{id}")
    public String updateTask(@PathVariable("id") Integer id, @ModelAttribute TaskDto taskDto) {
        taskService.updateTask(id, taskDto);
        return "redirect:/tasks"; // after update, go back to task list
    }
}
