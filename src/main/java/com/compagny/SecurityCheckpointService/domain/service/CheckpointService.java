package com.compagny.SecurityCheckpointService.domain.service;

import com.compagny.SecurityCheckpointService.domain.dto.CheckpointRequestDto;
import com.compagny.SecurityCheckpointService.domain.dto.CheckpointResponseDto;

import java.util.List;

public interface CheckpointService {
    CheckpointResponseDto create(CheckpointRequestDto request);

    CheckpointResponseDto getById(Long id);

    List<CheckpointResponseDto> getByPackageId(Long packageId);
}