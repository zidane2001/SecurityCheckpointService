package com.compagny.SecurityCheckpointService.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckpointRequestDto {
    
    private String locationId;
    private Long packageId;
    private String status;
    private String checkpointTime;

}
