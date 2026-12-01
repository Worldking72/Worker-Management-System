package com.example.workermanagement.service;

import com.example.workermanagement.entity.Worker;
import com.example.workermanagement.repository.WorkerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkerService {

    private final WorkerRepository workerRepository;

    public WorkerService(WorkerRepository workerRepository) {
        this.workerRepository = workerRepository;
    }

    public Worker addWorker(Worker worker) {
        return workerRepository.save(worker);
    }

    public List<Worker> getAllWorkers() {
        return workerRepository.findAll();
    }

    public Worker getWorkerById(String id) {
        return workerRepository.findById(id).orElse(null);
    }

    public Worker updateWorker(String id, Worker worker) {
        worker.setWorkerId(id);
        return workerRepository.save(worker);
    }

    public void deleteWorker(String id) {
        workerRepository.deleteById(id);
    }
}