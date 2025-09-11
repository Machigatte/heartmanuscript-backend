package com.heartmanuscript.service;

import com.heartmanuscript.model.Record;
import java.util.List;

public interface RecordService {
    Record createRecord(Record record);
    Record updateRecord(Record record);
    void deleteRecord(long id);
    Record getRecordById(long id);
    List<Record> getAllRecords();
    List<Record> getRecordsByType(String type);
}