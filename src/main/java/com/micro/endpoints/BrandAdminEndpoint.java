package com.micro.endpoints;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.micro.dto.BrandRequest;
import com.micro.dto.BrandResponse;
import com.micro.payload.ApiResponse;
import com.micro.payload.PageResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RequestMapping("/api/v1/admin/brands")
@Tag(name = "Admin Brand APIs", description = "APIs for admin to manage brands")
public interface BrandAdminEndpoint {

	// Create Brand
	@PostMapping
	@Operation(summary = "Create brand", description = "Admin can create a new brand")
	public ResponseEntity<ApiResponse<BrandResponse>> createBrand(@Valid @RequestBody BrandRequest brandRequest);

	@GetMapping("/{id}")
	@Operation(summary = "Get brand by ID", description = "Admin can get brand by ID")
	public ResponseEntity<ApiResponse<BrandResponse>> getBrandById(@PathVariable Long id);

	// Get all brand:
	@GetMapping
	@Operation(summary = "Get all brand", description = "Admin can get all brand -> all, active, inactive")
	public ResponseEntity<ApiResponse<PageResponse<BrandResponse>>> getAllBrand(
			@RequestParam(defaultValue = "0") Integer pageNo, @RequestParam(defaultValue = "10") Integer pageSize,
			@RequestParam(defaultValue = "id") String sortBy, @RequestParam(defaultValue = "asc") String sortDir,
			@RequestParam(defaultValue = "all") String status);

	@GetMapping("/search")
	@Operation(summary = "Search Brand", description = "Admin can search brand -> all, active, inactive")
	public ResponseEntity<ApiResponse<PageResponse<BrandResponse>>> searchBrand(@RequestParam String keyword,
			@RequestParam(defaultValue = "0") Integer pageNo, @RequestParam(defaultValue = "10") Integer pageSize,
			@RequestParam(defaultValue = "id") String sortBy, @RequestParam(defaultValue = "asc") String sortDir,
			@RequestParam(defaultValue = "all") String status);

	// Activate Brand
	@PatchMapping("/{id}/activate")
	@Operation(summary = "Activate Brand", description = "Admin can activate brand")
	public ResponseEntity<ApiResponse<Void>> activateBrand(@PathVariable Long id);

	// Deactivate Brand
	@PatchMapping("/{id}/deactivate")
	@Operation(summary = "Deactivate Brand", description = "Admin can deactivate brand")
	public ResponseEntity<ApiResponse<Void>> deactivateBrand(@PathVariable Long id);

	// Delete Brand
	@DeleteMapping("/{id}")
	@Operation(summary = "Delete Brand", description = "Admin can delete brand")
	public ResponseEntity<ApiResponse<Void>> deleteBrand(@PathVariable Long id);

	@PutMapping("/{id}")
	@Operation(summary = "Update Brand", description = "Admin can update brand")
	public ResponseEntity<ApiResponse<BrandResponse>> updateBrand(@PathVariable Long id,
			@Valid @RequestBody BrandRequest request);

}
