package com.example.sportrentpro2.repositories;

import com.example.sportrentpro2.entities.DamageRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DamageRecordRepository extends JpaRepository<DamageRecord, Long> {
}
