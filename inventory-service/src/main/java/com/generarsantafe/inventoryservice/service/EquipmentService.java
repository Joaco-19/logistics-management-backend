package com.generarsantafe.inventoryservice.service;

import com.generarsantafe.inventoryservice.model.Equipment;
import com.generarsantafe.inventoryservice.repository.EquipmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipmentService {

    private final EquipmentRepository equipmentRepository;

    // Método para agregar una nueva máquina al inventario
    public Equipment createEquipment(Equipment equipment) {
        // Más adelante, aquí agregaremos reglas de negocio reales.
        // Por ejemplo: verificar que el número de serie no esté duplicado antes de guardar.
        return equipmentRepository.save(equipment);
    }

    // Método para obtener todo el catálogo de maquinaria
    public List<Equipment> getAllEquipment() {
        return equipmentRepository.findAll();
    }

    // Método para buscar una máquina específica por su ID
    public Equipment getEquipmentById(String id) {
        return equipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error: La máquina con el ID proporcionado no existe en el inventario."));
    }
}