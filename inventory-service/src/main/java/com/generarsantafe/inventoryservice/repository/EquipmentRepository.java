package com.generarsantafe.inventoryservice.repository;

import com.generarsantafe.inventoryservice.model.Equipment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipmentRepository extends MongoRepository<Equipment, String> {

    // Spring Data MongoDB ya nos regala métodos como:
    // save(), findAll(), findById(), deleteById()

}