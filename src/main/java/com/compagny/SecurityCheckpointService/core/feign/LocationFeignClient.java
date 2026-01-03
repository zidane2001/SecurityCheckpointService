package com.compagny.SecurityCheckpointService.core.feign;

import com.compagny.SecurityCheckpointService.domain.dto.LocationResponseDto;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "location-service", fallback = LocationFeignClientFallback.class)
public interface LocationFeignClient {
    @GetMapping("/api/locations/{id}")
    LocationResponseDto getById(@PathVariable("id") String id);
}