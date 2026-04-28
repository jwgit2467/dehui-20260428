package com.dehui.property.modules.building.controller;

import com.dehui.property.common.Result;
import com.dehui.property.modules.building.entity.Building;
import com.dehui.property.modules.building.service.BuildingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/building")
@RequiredArgsConstructor
public class BuildingController {
    private final BuildingService buildingService;

    @GetMapping("/list")
    public Result<List<Building>> list() {
        return Result.success(buildingService.findAll());
    }

    @PostMapping("/save")
    public Result<Building> save(@RequestBody Building building) {
        return Result.success(buildingService.save(building));
    }
}
