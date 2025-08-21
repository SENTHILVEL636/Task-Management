package com.senthilvel.taskmanager.repository;

import com.senthilvel.taskmanager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
