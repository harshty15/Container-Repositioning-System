package com.crs.containerinventory.entity;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
public class ContainerInventoryKey implements Serializable {

    private String portId;

    private String containerType;
}
