package com.todoapp.controller;

import com.todoapp.dto.TaskRequestDTO;
import com.todoapp.dto.TaskResponseDTO;
import com.todoapp.payload.ApiResponse;
import com.todoapp.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    // ✅ CREATE
    @PostMapping
    public ResponseEntity<ApiResponse<TaskResponseDTO>> create(
            @Valid @RequestBody TaskRequestDTO dto) {

        TaskResponseDTO task = service.createTask(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<TaskResponseDTO>builder()
                        .message("Tâche créée avec succès")
                        .data(task)
                        .build());
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskResponseDTO>> update(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequestDTO dto) {

        TaskResponseDTO updatedTask = service.updateTask(id, dto);

        return ResponseEntity.ok(
                ApiResponse.<TaskResponseDTO>builder()
                        .message("Tâche mise à jour avec succès")
                        .data(updatedTask)
                        .build()
        );
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {

        service.deleteTask(id);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .message("Tâche supprimée avec succès")
                        .data(null)
                        .build()
        );
    }

    // ✅ GET ALL
    @GetMapping
    public ResponseEntity<ApiResponse<List<TaskResponseDTO>>> getAll() {

        List<TaskResponseDTO> tasks = service.getAllTasks();

        return ResponseEntity.ok(
                ApiResponse.<List<TaskResponseDTO>>builder()
                        .message("Tâches récupérées avec succès")
                        .data(tasks)
                        .build()
        );
    }

    // ✅ MARK AS COMPLETED
    @PatchMapping("/{id}/complete")
    public ResponseEntity<ApiResponse<TaskResponseDTO>> complete(
            @PathVariable Long id) {

        TaskResponseDTO completedTask = service.markAsCompleted(id);

        return ResponseEntity.ok(
                ApiResponse.<TaskResponseDTO>builder()
                        .message("Tâche marquée comme terminée")
                        .data(completedTask)
                        .build()
        );
    }
}
