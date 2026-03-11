package com.crs.containerinventory.repo;

import com.crs.containerinventory.entity.ContainerInventory;
import com.crs.containerinventory.entity.ContainerInventoryKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContainerInventoryRepo extends JpaRepository<ContainerInventory, ContainerInventoryKey> {
}
