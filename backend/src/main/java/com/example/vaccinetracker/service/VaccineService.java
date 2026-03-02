package com.example.vaccinetracker.service;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

import com.example.vaccinetracker.model.VaccineRecord;
import com.example.vaccinetracker.repository.VaccineRecordRepository;

@Service
public class VaccineService {

    private final VaccineRecordRepository repository;

    public VaccineService(VaccineRecordRepository repository) {
        this.repository = repository;
    }

    public VaccineRecord saveRecord(VaccineRecord record) {

        LocalDate nextDue = record.getDateTaken()
                                  .plusDays(record.getBoosterAfterDays());

        record.setNextDueDate(nextDue);

        return repository.save(record);
    }

    public List<VaccineRecord> getAllRecords() {
        return repository.findAll();
    }

    public VaccineRecord updateRecord(Long id, VaccineRecord updatedRecord) {

        VaccineRecord existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        existing.setPatientName(updatedRecord.getPatientName());
        existing.setVaccineName(updatedRecord.getVaccineName());
        existing.setDateTaken(updatedRecord.getDateTaken());
        existing.setDoseNumber(updatedRecord.getDoseNumber());
        existing.setBoosterAfterDays(updatedRecord.getBoosterAfterDays());

        LocalDate nextDue = updatedRecord.getDateTaken()
                .plusDays(updatedRecord.getBoosterAfterDays());

        existing.setNextDueDate(nextDue);

        return repository.save(existing);
    }

    public void deleteRecord(Long id) {
        repository.deleteById(id);
    }
}