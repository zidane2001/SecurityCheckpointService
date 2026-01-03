package com.compagny.SecurityCheckpointService.domain.service.impl;

import com.compagny.SecurityCheckpointService.domain.dto.CheckpointRequestDto;
import com.compagny.SecurityCheckpointService.domain.dto.CheckpointResponseDto;
import com.compagny.SecurityCheckpointService.domain.entity.Checkpoint;
import com.compagny.SecurityCheckpointService.domain.exceptions.CheckpointNotFoundException;
import com.compagny.SecurityCheckpointService.domain.mapper.CheckpointMapper;
import com.compagny.SecurityCheckpointService.domain.repository.CheckpointRepository;
import com.compagny.SecurityCheckpointService.domain.service.CheckpointService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
public class CheckpointServiceImpl implements CheckpointService {

    private static final String CHECKPOINT_NOT_FOUND_MESSAGE = "Checkpoint not found with id: ";

    private final CheckpointRepository checkpointRepository;
    private final CheckpointMapper checkpointMapper;

    @Override
    @Transactional
    public CheckpointResponseDto create(CheckpointRequestDto request) {
        Checkpoint entity = checkpointMapper.toEntity(request);
        Checkpoint saved = checkpointRepository.save(entity);
        return checkpointMapper.toResponseDto(saved);
    }

    @Override
    public CheckpointResponseDto getById(Long id) {
        Checkpoint entity = checkpointRepository.findById(id)
                .orElseThrow(() -> new CheckpointNotFoundException(CHECKPOINT_NOT_FOUND_MESSAGE + id));
        return checkpointMapper.toResponseDto(entity);
    }

    @Override
    public List<CheckpointResponseDto> getByPackageId(Long packageId) {
        List<Checkpoint> entities = checkpointRepository.findByPackageId(packageId);
        return checkpointMapper.toResponseDtoList(entities);
    }
}