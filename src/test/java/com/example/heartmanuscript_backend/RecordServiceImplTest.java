package com.example.heartmanuscript_backend;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.heartmanuscript.model.Record;
import com.heartmanuscript.service.RecordService;

@SpringBootTest(classes = com.heartmanuscript.HeartmanuscriptApplication.class)
@Transactional
public class RecordServiceImplTest {
    @Autowired
    private RecordService recordService;

    @Test
    void testCreateRecord() {
        Record record = new Record();
        record.setTitle("Test Title");
        record.setTimestamp("2025-09-11 12:00:00");
        record.setType("科研日记");
        record.setHead("Head content");
        record.setBody("Body content");
        record.setTail("Tail content");
        record.setAnalyse("Analysis content");

        Record saved = recordService.createRecord(record);
        Assertions.assertNotNull(saved.getId());
        Assertions.assertEquals("Test Title", saved.getTitle());
        Assertions.assertEquals("科研日记", saved.getType());
    }
}
