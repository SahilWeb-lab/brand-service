package com.micro.endpoints;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.micro.dto.BrandResponse;
import com.micro.payload.ApiResponse;
import com.micro.payload.PageResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RequestMapping("/api/v1/user/brands")
@Tag(name = "User Brand APIs", description = "APIs for users to view and search brands")
public interface BrandUserEndpoint {

	@GetMapping("/{id}")
	@Operation(summary = "Get brand by id", description = "User can get brand by id")
	public ResponseEntity<ApiResponse<BrandResponse>> getBrandById(@PathVariable Long id);
	
	@GetMapping
	@Operation(summary = "Get all brand", description = "User can get active brand only")
	public ResponseEntity<ApiResponse<PageResponse<BrandResponse>>> getAllBrand(
			@RequestParam(defaultValue = "0") Integer pageNo, @RequestParam(defaultValue = "10") Integer pageSize,
			@RequestParam(defaultValue = "id") String sortBy, @RequestParam(defaultValue = "asc") String sortDir);
	
	// Search brand:
		@GetMapping("/search")
		@Operation(summary = "Search Brand", description = "User can search active brand only")
		public ResponseEntity<ApiResponse<PageResponse<BrandResponse>>> searchBrand(
				@RequestParam String keyword,
				@RequestParam(defaultValue = "0") Integer pageNo,
				@RequestParam(defaultValue = "10") Integer pageSize,
				@RequestParam(defaultValue = "id") String sortBy,
				@RequestParam(defaultValue = "asc") String sortDir
				);
	
}
