package com.example.healthapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.healthapp.entity.HealthRecord;

public interface HealthRecordRepository extends JpaRepository<HealthRecord, Long> {
    List<HealthRecord> findByUserIdOrderByRecordDateDesc(Long id);
}
