package com.dehui.property.modules.building.service;

import com.dehui.property.modules.building.entity.Building;
import com.dehui.property.modules.building.repository.BuildingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BuildingService {
    private final BuildingRepository buildingRepository;

    public List<Building> findAll() {
        return buildingRepository.findAll();
    }

    public Building save(Building building) {
        return buildingRepository.save(building);
    }
}
