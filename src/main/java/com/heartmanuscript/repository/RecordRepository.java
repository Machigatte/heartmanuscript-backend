package com.heartmanuscript.repository;

import com.heartmanuscript.model.Record;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecordRepository extends JpaRepository<Record, String> {
    List<Record> findByType(String type);
    List<Record> findByTitleContainingIgnoreCase(String keyword);
    List<Record> findAllByOrderByCreatedAtDesc();
}