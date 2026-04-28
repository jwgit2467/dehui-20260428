package com.dehui.property.modules.workorder.controller;

import com.dehui.property.common.Result;
import com.dehui.property.modules.workorder.entity.WorkOrder;
import com.dehui.property.modules.workorder.service.WorkOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/workorder")
@RequiredArgsConstructor
public class WorkOrderController {
    private final WorkOrderService workOrderService;

    @GetMapping("/list")
    public Result<List<WorkOrder>> list() {
        return Result.success(workOrderService.findAll());
    }

    @PostMapping("/save")
    public Result<WorkOrder> save(@RequestBody WorkOrder workOrder) {
        return Result.success(workOrderService.save(workOrder));
    }
}
