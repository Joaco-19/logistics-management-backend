package com.generarsantafe.inventoryservice.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(value = "equipment")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Equipment {

    @Id
    private String id;

    private String name;           // ej. Excavadora oruga Caterpillar 320
    private String type;           // ej. MAQUINARIA_PESADA, GENERADOR, VEHICULO
    private String serialNumber;   // Número de serie único
    private String status;         // ej. DISPONIBLE, ALQUILADA, EN_MANTENIMIENTO
    private Double dailyRate;      // Precio de alquiler por día
}