package com.micro.service;

import com.micro.dto.BrandRequest;
import com.micro.dto.BrandResponse;
import com.micro.payload.PageResponse;

public interface BrandService {

	 // Create
    BrandResponse createBrand(BrandRequest request);

    // Update
    BrandResponse updateBrand(Long id, BrandRequest request);

    // Get by ID : USER
    BrandResponse getBrandByIdForUser(Long id);
    
//    Get by Id : Admin
    BrandResponse getBrandByIdForAdmin(Long id);

    // Get all with pagination + sorting : Admin
    PageResponse<BrandResponse> getAllBrands(
            Integer pageNo,
            Integer pageSize,
            String sortBy,
            String sortDir,
            String status
    );

    // Search by keyword (name / description)
    PageResponse<BrandResponse> searchBrands(
            String keyword,
            Integer pageNo,
            Integer pageSize,
            String sortBy,
            String sortDir,
            String status
    );

    // Activate brand
    void activateBrand(Long id);

    // Deactivate brand
    void deactivateBrand(Long id);

    // Soft delete
    void deleteBrand(Long id);

    // Get only active brands (for Product service usage)
    PageResponse<BrandResponse> getActiveBrands(
            Integer pageNo,
            Integer pageSize,
            String sortBy,
            String sortDir
    );
	
}
