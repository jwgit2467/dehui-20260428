package com.dehui.property.modules.building.repository;

import com.dehui.property.modules.building.entity.Building;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BuildingRepository extends JpaRepository<Building, Long> {
}
