package com.crs.containerinventory.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class ContainerInventory {

    @EmbeddedId
    private ContainerInventoryKey compositKey;

    private int availableContainers;

    private LocalDateTime lastUpdated;
}
