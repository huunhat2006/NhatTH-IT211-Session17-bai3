package com.restaurant.session17bai3.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ProjectManagementController {

    @PostMapping("/projects")
    @PreAuthorize("hasRole('PO')")
    public String createProject() {
        return "Du an moi da duoc tao boi Product Owner.";
    }

    @PutMapping("/sprints/{id}")
    @PreAuthorize("hasRole('SM')")
    public String manageSprint(@PathVariable UUID id) {
        return "Sprint " + id + " da duoc quan ly boi Scrum Master.";
    }

    @PutMapping("/tasks/{taskId}/status")
    @PreAuthorize("(hasRole('DEV') or hasRole('QA')) and @taskService.isTaskOwner(#taskId, authentication.name)")
    public String updateTaskStatus(@PathVariable UUID taskId) {
        return "Trang thai tac vu " + taskId + " da duoc cap nhat.";
    }

    @DeleteMapping("/tasks/{taskId}")
    @PreAuthorize("hasRole('PO') or @taskService.isTaskOwner(#taskId, authentication.name)")
    public String deleteTask(@PathVariable UUID taskId) {
        return "Tac vu " + taskId + " da duoc xoa.";
    }
}