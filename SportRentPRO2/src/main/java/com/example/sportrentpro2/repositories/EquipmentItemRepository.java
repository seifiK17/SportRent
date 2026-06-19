package com.example.sportrentpro2.repositories;

import com.example.sportrentpro2.entities.EquipmentItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipmentItemRepository extends JpaRepository<EquipmentItem, Long> {
}