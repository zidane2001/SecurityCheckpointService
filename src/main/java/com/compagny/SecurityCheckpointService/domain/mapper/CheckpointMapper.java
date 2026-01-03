package com.compagny.SecurityCheckpointService.domain.mapper;

import com.compagny.SecurityCheckpointService.domain.dto.CheckpointRequestDto;
import com.compagny.SecurityCheckpointService.domain.dto.CheckpointResponseDto;
import com.compagny.SecurityCheckpointService.domain.entity.Checkpoint;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CheckpointMapper {

    @Mapping(target = "checkpointId", ignore = true)
    @Mapping(target = "status")
    @Mapping(target = "checkpointTime")
    Checkpoint toEntity(CheckpointRequestDto dto);

    @Mapping(target = "status")
    @Mapping(target = "checkpointTime")
    CheckpointResponseDto toResponseDto(Checkpoint entity);

    List<CheckpointResponseDto> toResponseDtoList(List<Checkpoint> entities);
}