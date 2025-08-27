package com.chhabinath.task_management.service;

import java.util.List;

import com.chhabinath.task_management.dto.TaskDto;
import com.chhabinath.task_management.entity.Task;

import jakarta.servlet.http.HttpSession;

public interface TaskService {
	public Task createTask(TaskDto taskDto, HttpSession session);

	public List<Task> showAllTask(String email);

	public void deleteTask(Integer taskId, String userEmail);

	public Task getTaskById(Integer id);

	public Task updateTask(Integer id, TaskDto taskDto);

}
