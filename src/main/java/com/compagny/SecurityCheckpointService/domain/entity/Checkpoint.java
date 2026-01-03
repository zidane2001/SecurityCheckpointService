package com.compagny.SecurityCheckpointService.domain.entity;

import java.time.LocalDateTime;
import com.compagny.SecurityCheckpointService.domain.common.StatusCheckpoint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "checkpoints")
public class Checkpoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long checkpointId;

    @Column(nullable = false)
    private String locationId;

    @Column(nullable = false)
    private Long packageId;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private StatusCheckpoint status;

    @Column(nullable = false)
    private LocalDateTime checkpointTime;

}
