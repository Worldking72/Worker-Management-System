package com.example.workermanagement.repository;

import com.example.workermanagement.entity.Worker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkerRepository extends JpaRepository<Worker, String> {

}