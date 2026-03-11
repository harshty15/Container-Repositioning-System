package com.crs.containerinventory.service;

import com.crs.containerinventory.entity.ContainerInventory;
import com.crs.containerinventory.repo.ContainerInventoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContainerService {

    @Autowired
    private ContainerInventoryRepo repo;

    public boolean saveDetails(ContainerInventory containerInventory)
    {
       repo.save(containerInventory);
       return true;
    }
}
