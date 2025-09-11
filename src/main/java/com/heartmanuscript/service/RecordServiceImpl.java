package com.heartmanuscript.service;

import com.heartmanuscript.model.Record;
import com.heartmanuscript.repository.RecordRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RecordServiceImpl implements RecordService {
    private final RecordRepository recordRepository;

    @Override
    public Record createRecord(Record record) {
        // record.setCreatedAt(LocalDateTime.now());
        return recordRepository.save(record);
    }

    @Override
    public Record updateRecord(Record record) {
        Record existing = recordRepository.findById(record.getId())
            .orElseThrow(() -> new RuntimeException("Record not found"));
        
        existing.setTitle(record.getTitle());
        existing.setHead(record.getHead());
        existing.setBody(record.getBody());
        existing.setTail(record.getTail());
        existing.setAnalyse(record.getAnalyse());
        existing.setType(record.getType());
        
        return recordRepository.save(existing);
    }

    @Override
    public void deleteRecord(long id) {
        recordRepository.deleteById(id);
    }

    @Override
    public Record getRecordById(long id) {
        return recordRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Record not found"));
    }

    @Override
    public List<Record> getAllRecords() {
        return recordRepository.findAllByOrderByCreatedAtDesc();
    }

    @Override
    public List<Record> getRecordsByType(String type) {
        return recordRepository.findByType(type);
    }
}