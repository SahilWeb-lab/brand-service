package com.micro.mapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.micro.dto.BrandRequest;
import com.micro.dto.BrandResponse;
import com.micro.model.Brand;

@Component
public class BrandMapper {

    // Convert Request DTO → Entity
    public Brand toEntity(BrandRequest request) {

        if (request == null) {
            return null;
        }

        return Brand.builder()
                .name(request.getName())
                .description(request.getDescription())
                .logoUrl(request.getLogoUrl())
                .status(true) // default active on create
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    // Convert Entity → Response DTO
    public BrandResponse toDTO(Brand brand) {

        if (brand == null) {
            return null;
        }

        return BrandResponse.builder()
                .id(brand.getId())
                .name(brand.getName())
                .description(brand.getDescription())
                .logoUrl(brand.getLogoUrl())
                .status(brand.getStatus())
                .createdAt(brand.getCreatedAt())
                .updatedAt(brand.getUpdatedAt())
                .build();
    }
}