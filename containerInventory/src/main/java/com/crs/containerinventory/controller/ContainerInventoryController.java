package com.crs.containerinventory.controller;

import com.crs.containerinventory.entity.ContainerInventory;
import com.crs.containerinventory.service.ContainerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ContainerInventoryController {

    @Autowired
    private ContainerService containerService;

    @PostMapping("/create")
    public ResponseEntity<String> saveContainer(@RequestBody ContainerInventory container)
    {
       containerService.saveDetails(container);
       return ResponseEntity.status(HttpStatus.CREATED)
               .body("container created");
    }
}
