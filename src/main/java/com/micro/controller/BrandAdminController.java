package com.micro.controller;

import org.springframework.http.HttpStatus;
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
import org.springframework.web.bind.annotation.RestController;

import com.micro.dto.BrandRequest;
import com.micro.dto.BrandResponse;
import com.micro.endpoints.BrandAdminEndpoint;
import com.micro.payload.ApiResponse;
import com.micro.payload.PageResponse;
import com.micro.service.BrandService;
import com.micro.util.ApiResponseUtil;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class BrandAdminController implements BrandAdminEndpoint {

	private final BrandService brandService;

	// Create Brand
	public ResponseEntity<ApiResponse<BrandResponse>> createBrand(@Valid @RequestBody BrandRequest brandRequest) {
		BrandResponse brandResponse = brandService.createBrand(brandRequest);
		return ApiResponseUtil.success(brandResponse, "Brand created successfully!", HttpStatus.CREATED);
	}

	// Get Brand By Id
	public ResponseEntity<ApiResponse<BrandResponse>> getBrandById(@PathVariable Long id) {
		BrandResponse response = brandService.getBrandByIdForAdmin(id);
		return ApiResponseUtil.success(response, "Brand fetched successfully!", HttpStatus.OK);
	}

	// Get all brand:
	public ResponseEntity<ApiResponse<PageResponse<BrandResponse>>> getAllBrand(
			@RequestParam(defaultValue = "0") Integer pageNo, @RequestParam(defaultValue = "10") Integer pageSize,
			@RequestParam(defaultValue = "id") String sortBy, @RequestParam(defaultValue = "asc") String sortDir,
			@RequestParam(defaultValue = "all") String status) {
		PageResponse<BrandResponse> pageResponse = brandService.getAllBrands(pageNo, pageSize, sortBy, sortDir, status);
		int totalBrands = pageResponse.getContent().size();
		return ApiResponseUtil.success(pageResponse, totalBrands + " brand found!", HttpStatus.OK);
	}

	// Search brand:
	public ResponseEntity<ApiResponse<PageResponse<BrandResponse>>> searchBrand(@RequestParam String keyword,
			@RequestParam(defaultValue = "0") Integer pageNo, @RequestParam(defaultValue = "10") Integer pageSize,
			@RequestParam(defaultValue = "id") String sortBy, @RequestParam(defaultValue = "asc") String sortDir,
			@RequestParam(defaultValue = "all") String status) {
		PageResponse<BrandResponse> pageResponse = brandService.searchBrands(keyword, pageNo, pageSize, sortBy, sortDir,
				status);
		int totalBrands = pageResponse.getContent().size();
		return ApiResponseUtil.success(pageResponse, totalBrands + " brand found!", HttpStatus.OK);
	}

	// Activate Brand
	public ResponseEntity<ApiResponse<Void>> activateBrand(@PathVariable Long id) {
		brandService.activateBrand(id);
		return ApiResponseUtil.success(null, "Brand activated successfully!", HttpStatus.OK);
	}

	// Deactivate Brand
	public ResponseEntity<ApiResponse<Void>> deactivateBrand(@PathVariable Long id) {
		brandService.deactivateBrand(id);
		return ApiResponseUtil.success(null, "Brand deactivated successfully!", HttpStatus.OK);
	}

	// Delete Brand
	public ResponseEntity<ApiResponse<Void>> deleteBrand(@PathVariable Long id) {

		brandService.deleteBrand(id);

		return ApiResponseUtil.success(null, "Brand deleted successfully!", HttpStatus.OK);
	}

	// Update Brand
	public ResponseEntity<ApiResponse<BrandResponse>> updateBrand(@PathVariable Long id,
			@Valid @RequestBody BrandRequest request) {
		BrandResponse response = brandService.updateBrand(id, request);
		return ApiResponseUtil.success(response, "Brand updated successfully!", HttpStatus.OK);
	}

}
