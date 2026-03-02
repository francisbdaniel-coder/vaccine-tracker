package com.example.vaccinetracker.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.vaccinetracker.model.VaccineRecord;
import com.example.vaccinetracker.service.VaccineService;

@RestController
@RequestMapping("/api/vaccines")
@CrossOrigin
public class VaccineController {

    private final VaccineService service;

    public VaccineController(VaccineService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<VaccineRecord> addRecord(@RequestBody VaccineRecord record) {
        VaccineRecord saved = service.saveRecord(record);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // READ ALL
    @GetMapping
    public List<VaccineRecord> getAll() {
        return service.getAllRecords();
    }

    // UPDATE
    @PutMapping("/{id}")
    public VaccineRecord updateRecord(@PathVariable Long id,
                                       @RequestBody VaccineRecord record) {
        return service.updateRecord(id, record);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteRecord(@PathVariable Long id) {
        service.deleteRecord(id);
    }
}