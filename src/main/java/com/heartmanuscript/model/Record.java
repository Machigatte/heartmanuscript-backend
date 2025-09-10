package com.heartmanuscript.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "records")
public class Record {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String head;

    @Column(columnDefinition = "TEXT")
    private String body;

    @Column(columnDefinition = "TEXT")
    private String tail;

    @Column(columnDefinition = "TEXT", name = "analysis")
    private String analyse;

    @Column(nullable = false)
    private String type; // 周报/科研日记等

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // 向量嵌入字段 (后续AI功能使用)
    @Column(columnDefinition = "TEXT")
    private String embedding; // 暂时用String存储，后续AI功能实现后再优化
}