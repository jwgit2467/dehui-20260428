package com.dehui.property.modules.contract.repository;

import com.dehui.property.modules.contract.entity.Contract;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContractRepository extends JpaRepository<Contract, Long> {
}
