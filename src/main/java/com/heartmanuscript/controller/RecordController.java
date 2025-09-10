package com.heartmanuscript.controller;

import com.heartmanuscript.model.Record;
import com.heartmanuscript.service.RecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/records")
@RequiredArgsConstructor
public class RecordController {
    private final RecordService recordService;

    @PostMapping
    public ResponseEntity<Record> createRecord(@RequestBody Record record) {
        return ResponseEntity.ok(recordService.createRecord(record));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Record> updateRecord(
            @PathVariable String id, 
            @RequestBody Record record) {
        record.setId(id);
        return ResponseEntity.ok(recordService.updateRecord(record));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecord(@PathVariable String id) {
        recordService.deleteRecord(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Record> getRecordById(@PathVariable String id) {
        return ResponseEntity.ok(recordService.getRecordById(id));
    }

    @GetMapping
    public ResponseEntity<List<Record>> getAllRecords() {
        return ResponseEntity.ok(recordService.getAllRecords());
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<Record>> getRecordsByType(@PathVariable String type) {
        return ResponseEntity.ok(recordService.getRecordsByType(type));
    }
}