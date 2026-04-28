package com.dehui.property.modules.equipment.entity;

import com.dehui.property.common.BaseEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "equipment")
public class Equipment extends BaseEntity {
    @Column(nullable = false)
    private String equipmentName;
    
    private String equipmentCode;
    
    private String equipmentType;
    
    private String location;
    
    private String status;
    
    private String manufacturer;
    
    private String model;
}
