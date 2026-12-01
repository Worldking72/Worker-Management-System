package com.example.workermanagement.controller;

import com.example.workermanagement.entity.Worker;
import com.example.workermanagement.service.WorkerService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/workers")
@CrossOrigin(origins = "*")
public class WorkerController {

    private final WorkerService workerService;

    public WorkerController(WorkerService workerService) {
        this.workerService = workerService;
    }

    // CREATE
    @PostMapping
    public Worker addWorker(@RequestBody Worker worker) {
        return workerService.addWorker(worker);
    }

    // READ ALL
    @GetMapping
    public List<Worker> getAllWorkers() {
        return workerService.getAllWorkers();
    }

    // READ ONE
    @GetMapping("/{id}")
    public Worker getWorkerById(@PathVariable String id) {
        return workerService.getWorkerById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Worker updateWorker(@PathVariable String id,
                               @RequestBody Worker worker) {
        return workerService.updateWorker(id, worker);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteWorker(@PathVariable String id) {
        workerService.deleteWorker(id);
    }
}