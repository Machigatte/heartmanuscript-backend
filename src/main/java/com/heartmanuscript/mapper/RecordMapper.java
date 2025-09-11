package com.heartmanuscript.mapper;

import com.heartmanuscript.dto.RecordDTO;
import com.heartmanuscript.model.Record;

import java.time.LocalDateTime;

import org.mapstruct.*;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface RecordMapper {
    RecordMapper INSTANCE = Mappers.getMapper(RecordMapper.class);
    
    @Mapping(target = "id", source = "id")
    @Mapping(target = "title", source = "title")
    @Mapping(target = "timestamp", source = "timestamp")
    @Mapping(target = "type", source = "type")
    @Mapping(target = "head", source = "head")
    @Mapping(target = "body", source = "body")
    @Mapping(target = "tail", source = "tail")
    @Mapping(target = "analyse", source = "analyse")
    RecordDTO toDto(Record record);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "title", source = "title")
    @Mapping(target = "timestamp", source = "timestamp")
    @Mapping(target = "type", source = "type")
    @Mapping(target = "head", source = "head")
    @Mapping(target = "body", source = "body")
    @Mapping(target = "tail", source = "tail")
    @Mapping(target = "analyse", source = "analyse")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Record toEntity(RecordDTO dto);

    @AfterMapping
    default void setTimestamps(@MappingTarget Record record) {
        if (record.getCreatedAt() == null) {
            record.setCreatedAt(LocalDateTime.now());
        }
        record.setUpdatedAt(LocalDateTime.now());
    }
}