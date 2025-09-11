package com.heartmanuscript.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RecordDTO {
    private Long id;
    
    @NotBlank
    private String title;

    @NotBlank
    private String timestamp;

    @NotBlank
    private String type;

    private String head;
    private String body;
    private String tail;
    private String analyse;
}