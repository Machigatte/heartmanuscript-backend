package com.heartmanuscript.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "records")
public class Record {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String timestamp; // 时间

    @Column(nullable = false)
    private String type; // 信息属性（周报/科研日记）

    @Column(columnDefinition = "TEXT")
    private String head;

    @Column(columnDefinition = "TEXT")
    private String body;

    @Column(columnDefinition = "TEXT")
    private String tail;

    @Column(columnDefinition = "TEXT", name = "analysis")
    private String analyse;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public void updateFrom(Record other) {
        this.title = other.title;
        this.timestamp = other.timestamp;
        this.type = other.type;
        this.head = other.head;
        this.body = other.body;
        this.tail = other.tail;
        this.analyse = other.analyse;
    }
}