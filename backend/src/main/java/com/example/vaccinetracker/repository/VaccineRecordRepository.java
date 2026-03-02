package com.example.vaccinetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.vaccinetracker.model.VaccineRecord;

public interface VaccineRecordRepository extends JpaRepository<VaccineRecord, Long> {
}