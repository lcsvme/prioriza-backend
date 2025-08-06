package com.lcsvme.prioriza.repository;

import com.lcsvme.prioriza.model.Task;
import com.lcsvme.prioriza.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUser(User user);
}
