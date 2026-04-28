package com.dehui.property.modules.equipment.controller;

import com.dehui.property.common.Result;
import com.dehui.property.modules.equipment.entity.Equipment;
import com.dehui.property.modules.equipment.service.EquipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/equipment")
@RequiredArgsConstructor
public class EquipmentController {
    private final EquipmentService equipmentService;

    @GetMapping("/list")
    public Result<List<Equipment>> list() {
        return Result.success(equipmentService.findAll());
    }

    @PostMapping("/save")
    public Result<Equipment> save(@RequestBody Equipment equipment) {
        return Result.success(equipmentService.save(equipment));
    }
}
