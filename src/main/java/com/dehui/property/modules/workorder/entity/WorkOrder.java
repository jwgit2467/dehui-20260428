package com.dehui.property.modules.workorder.entity;

import com.dehui.property.common.BaseEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "work_order")
public class WorkOrder extends BaseEntity {
    @Column(nullable = false, unique = true)
    private String orderNumber;
    
    private String title;
    
    private String description;
    
    private String category;
    
    private String priority;
    
    private Long reporterId;
    
    private Long handlerId;
    
    private String status;
    
    private String location;
}
