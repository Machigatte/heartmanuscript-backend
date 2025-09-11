package com.heartmanuscript.service;

import com.heartmanuscript.dto.RecordDTO;
import com.heartmanuscript.mapper.RecordMapper;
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
    private final RecordMapper recordMapper;

    @Override
    public RecordDTO createRecord(RecordDTO recordDTO) {
        Record record = recordMapper.toEntity(recordDTO);
        Record savedRecord = recordRepository.save(record);
        return recordMapper.toDto(savedRecord);
    }

    @Override
    public RecordDTO updateRecord(RecordDTO recordDTO) {
        Record existing = recordRepository.findById(recordDTO.getId())
            .orElseThrow(() -> new RuntimeException("Record not found"));
        
        Record updatedRecord = recordMapper.toEntity(recordDTO);
        existing.updateFrom(updatedRecord);
        
        return recordMapper.toDto(recordRepository.save(existing));
    }

    @Override
    public void deleteRecord(long id) {
        recordRepository.deleteById(id);
    }

    @Override
    public RecordDTO getRecordById(long id) {
        return recordMapper.toDto(
            recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"))
        );
    }

    @Override
    public List<RecordDTO> getAllRecords() {
        return recordRepository.findAllByOrderByCreatedAtDesc()
            .stream()
            .map(recordMapper::toDto)
            .toList();
    }

    @Override
    public List<RecordDTO> getRecordsByType(String type) {
        return recordRepository.findByType(type)
            .stream()
            .map(recordMapper::toDto)
            .toList();
    }
}