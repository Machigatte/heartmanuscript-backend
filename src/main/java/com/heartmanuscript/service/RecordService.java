package com.heartmanuscript.service;

import com.heartmanuscript.dto.RecordDTO;
import java.util.List;

public interface RecordService {
    RecordDTO createRecord(RecordDTO recordDTO);
    RecordDTO updateRecord(RecordDTO recordDTO);
    void deleteRecord(long id);
    RecordDTO getRecordById(long id);
    List<RecordDTO> getAllRecords();
    List<RecordDTO> getRecordsByType(String type);
}