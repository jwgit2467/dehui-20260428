package com.dehui.property.modules.equipment.repository;

import com.dehui.property.modules.equipment.entity.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
}
