package com.dehui.property.modules.contract.controller;

import com.dehui.property.common.Result;
import com.dehui.property.modules.contract.entity.Contract;
import com.dehui.property.modules.contract.service.ContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/contract")
@RequiredArgsConstructor
public class ContractController {
    private final ContractService contractService;

    @GetMapping("/list")
    public Result<List<Contract>> list() {
        return Result.success(contractService.findAll());
    }

    @PostMapping("/save")
    public Result<Contract> save(@RequestBody Contract contract) {
        return Result.success(contractService.save(contract));
    }
}
