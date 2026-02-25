package com.generarsantafe.inventoryservice.controller;

import com.generarsantafe.inventoryservice.model.Equipment;
import com.generarsantafe.inventoryservice.service.EquipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipment")
@RequiredArgsConstructor
public class EquipmentController {

    private final EquipmentService equipmentService;

    // Endpoint para CREAR una nueva máquina (POST)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Equipment createEquipment(@RequestBody Equipment equipment) {
        return equipmentService.createEquipment(equipment);
    }

    // Endpoint para OBTENER todo el catálogo (GET)
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Equipment> getAllEquipment() {
        return equipmentService.getAllEquipment();
    }

    // Endpoint para OBTENER una máquina por su ID (GET)
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Equipment getEquipmentById(@PathVariable String id) {
        return equipmentService.getEquipmentById(id);
    }
}