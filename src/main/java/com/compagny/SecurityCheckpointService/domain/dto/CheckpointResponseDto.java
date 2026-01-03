package com.compagny.SecurityCheckpointService.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CheckpointResponseDto {

    private Long checkpointId;
    private String locationId;
    private Long packageId;
    private String status;
    private String checkpointTime;

}
