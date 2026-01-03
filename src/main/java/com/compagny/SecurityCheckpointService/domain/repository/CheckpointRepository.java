package com.compagny.SecurityCheckpointService.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.compagny.SecurityCheckpointService.domain.entity.Checkpoint;

import java.util.List;

public interface CheckpointRepository extends JpaRepository<Checkpoint, Long> {
    List<Checkpoint> findByPackageId(Long packageId);
}