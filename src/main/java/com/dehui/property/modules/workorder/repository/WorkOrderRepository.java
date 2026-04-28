package com.dehui.property.modules.workorder.repository;

import com.dehui.property.modules.workorder.entity.WorkOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkOrderRepository extends JpaRepository<WorkOrder, Long> {
}
