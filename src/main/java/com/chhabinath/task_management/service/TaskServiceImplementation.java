package com.chhabinath.task_management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.chhabinath.task_management.dto.TaskDto;
import com.chhabinath.task_management.entity.Task;
import com.chhabinath.task_management.entity.User;
import com.chhabinath.task_management.repository.TaskRepository;

import jakarta.servlet.http.HttpSession;

@Service
public class TaskServiceImplementation implements TaskService {

	private final TaskRepository taskRepository;
	

	public TaskServiceImplementation(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
		
	}

	@Override
	public Task createTask(TaskDto taskDto, HttpSession session) {
		User user = (User) session.getAttribute("user");
		if (user == null) {
			throw new RuntimeException("User not logged in. Please log in first.");
		}

		Task task = new Task();
		task.setTitle(taskDto.getTitle());
		task.setDescription(taskDto.getDescription());
		task.setDeadline(taskDto.getDeadline());
		task.setPriority(taskDto.getPriority());
		task.setStatus(taskDto.getStatus());
		task.setUser(user);

		Task savedTask = taskRepository.save(task);
		System.out.println("Saved task ID: " + savedTask.getTaskId());

		return savedTask;

	}

	@Override
	public List<Task> showAllTask(String email) {
		return taskRepository.findAllByUserEmail(email);
	}

	@Override
	public void deleteTask(Integer taskId, String userEmail) {
		
		Task task = taskRepository.findById(taskId).orElseThrow(()-> new RuntimeException("Task not Found"));
		if (!task.getUser().getEmail().equals(userEmail)) {
	        throw new RuntimeException("Unauthorized action");
	    }

	    taskRepository.delete(task);

	}
	
	public Task getTaskById(Integer id) {
        return taskRepository.findById(id).orElse(null);
    }

    public Task updateTask(Integer id, TaskDto taskDto) {
        Optional<Task> optionalTask = taskRepository.findById(id);
        if (optionalTask.isPresent()) {
            Task task = optionalTask.get();
            task.setTitle(taskDto.getTitle());
            task.setDescription(taskDto.getDescription());
            task.setDeadline(taskDto.getDeadline());
            task.setStatus(taskDto.getStatus());
            return taskRepository.save(task);
        }
        return null;
    }

}
