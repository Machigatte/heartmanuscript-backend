package com.heartmanuscript.controller;

import com.heartmanuscript.dto.RecordDTO;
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
    public ResponseEntity<RecordDTO> createRecord(@RequestBody RecordDTO recordDTO) {
        return ResponseEntity.ok(recordService.createRecord(recordDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RecordDTO> updateRecord(
            @PathVariable long id, 
            @RequestBody RecordDTO recordDTO) {
        recordDTO.setId(id);
        return ResponseEntity.ok(recordService.updateRecord(recordDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecord(@PathVariable long id) {
        recordService.deleteRecord(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RecordDTO> getRecordById(@PathVariable long id) {
        return ResponseEntity.ok(recordService.getRecordById(id));
    }

    @GetMapping
    public ResponseEntity<List<RecordDTO>> getAllRecords() {
        return ResponseEntity.ok(recordService.getAllRecords());
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<RecordDTO>> getRecordsByType(@PathVariable String type) {
        return ResponseEntity.ok(recordService.getRecordsByType(type));
    }
}