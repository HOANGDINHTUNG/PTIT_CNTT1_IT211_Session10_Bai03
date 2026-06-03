package com.re.bai03.controller;

import com.re.bai03.entity.WarehouseKeeper;
import com.re.bai03.repository.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/keepers")
@RequiredArgsConstructor
public class WarehouseKeeperController {
    private final WarehouseKeeperRepository keeperRepository;

    @PostMapping
    public WarehouseKeeper createKeeper(@RequestBody WarehouseKeeper keeper) {
        return keeperRepository.save(keeper);
    }
}
