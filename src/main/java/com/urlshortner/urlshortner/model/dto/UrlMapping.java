package com.urlshortner.urlshortner.model.dto;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class UrlMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 2048)
    private String url;

    @Column(unique = true, nullable = false, length = 10)
    private String shortCode;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Long accessCount = 0L;
}
