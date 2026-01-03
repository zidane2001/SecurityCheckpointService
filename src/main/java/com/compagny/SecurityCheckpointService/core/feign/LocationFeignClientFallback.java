package com.compagny.SecurityCheckpointService.core.feign;

import com.compagny.SecurityCheckpointService.domain.dto.LocationResponseDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class LocationFeignClientFallback implements LocationFeignClient {

    @Override
    public LocationResponseDto getById(String id) {
        log.error("Location service is unavailable, returning default location for id: {}", id);
        LocationResponseDto dto = new LocationResponseDto();
        dto.setId(id);
        dto.setCity("Unknown");
        dto.setZone("Unknown");
        dto.setCheckpointAvailable(false);
        return dto;
    }
}