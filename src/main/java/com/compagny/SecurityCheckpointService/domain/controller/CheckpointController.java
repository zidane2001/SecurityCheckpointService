package com.compagny.SecurityCheckpointService.domain.controller;

import com.compagny.SecurityCheckpointService.domain.dto.CheckpointRequestDto;
import com.compagny.SecurityCheckpointService.domain.dto.CheckpointResponseDto;
import com.compagny.SecurityCheckpointService.domain.service.CheckpointService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/checkpoints")
@RequiredArgsConstructor
@Tag(name = "Checkpoint Management", description = "APIs for managing security checkpoints")
public class CheckpointController {

    private final CheckpointService checkpointService;

    @PostMapping
    @Operation(summary = "Create a new checkpoint")
    public ResponseEntity<CheckpointResponseDto> create(@Valid @RequestBody CheckpointRequestDto request) {
        CheckpointResponseDto response = checkpointService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get checkpoint by ID")
    public ResponseEntity<CheckpointResponseDto> getById(@PathVariable Long id) {
        CheckpointResponseDto response = checkpointService.getById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/package/{packageId}")
    @Operation(summary = "Get checkpoints by package ID")
    public ResponseEntity<List<CheckpointResponseDto>> getByPackageId(@PathVariable Long packageId) {
        List<CheckpointResponseDto> responses = checkpointService.getByPackageId(packageId);
        return ResponseEntity.ok(responses);
    }
}
