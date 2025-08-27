package com.chhabinath.task_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chhabinath.task_management.entity.Task;
import com.chhabinath.task_management.entity.User;

@Repository
public interface TaskRepository extends JpaRepository<Task, Integer>{

	List<Task> findAllByUser(User user);               
    List<Task> findAllByUserEmail(String email);
}
