package com.micro.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.micro.dto.BrandRequest;
import com.micro.dto.BrandResponse;
import com.micro.exception.ResourceNotFoundException;
import com.micro.exception.ResourceStateException;
import com.micro.mapper.BrandMapper;
import com.micro.mapper.PageResponseMapper;
import com.micro.model.Brand;
import com.micro.payload.PageResponse;
import com.micro.repository.BrandRepository;
import com.micro.service.BrandService;
import com.micro.util.PageableUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {

	private final BrandRepository brandRepository;
	private final BrandMapper brandMapper;

	@Override
	public BrandResponse createBrand(BrandRequest request) {
		Brand brand = brandMapper.toEntity(request);
		Brand savedBrand = brandRepository.save(brand);
		return brandMapper.toDTO(savedBrand);
	}

	@Override
	public BrandResponse updateBrand(Long id, BrandRequest request) {
		Brand existingBrand = getExistingBrand(id);

//		Update brand:
		existingBrand.setDescription(request.getDescription());
		existingBrand.setLogoUrl(request.getLogoUrl());
		existingBrand.setName(request.getName());

		Brand updatedBrand = brandRepository.save(existingBrand);

		return brandMapper.toDTO(updatedBrand);
	}

	@Override
	public BrandResponse getBrandByIdForAdmin(Long id) {
		Brand existingBrand = getExistingBrand(id);
		return brandMapper.toDTO(existingBrand);
	}

	@Override
	public BrandResponse getBrandByIdForUser(Long id) {
		Brand brand = brandRepository.findByIdAndStatusTrue(id)
				.orElseThrow(() -> new ResourceNotFoundException("Brand not found with id [" + id + "]"));
		return brandMapper.toDTO(brand);
	}

	@Override
	public PageResponse<BrandResponse> getAllBrands(Integer pageNo, Integer pageSize, String sortBy, String sortDir,
			String status) {
		Pageable pageable = PageableUtil.createPageable(pageNo, pageSize, sortBy, sortDir);
		Page<Brand> brandPage = null;
		
		if(status.equals("active"))
			brandPage = brandRepository.findByStatusTrue(pageable);
		else if(status.equals("inactive"))
			brandPage = brandRepository.findByStatusFalse(pageable);
		else 
			brandPage = brandRepository.findAll(pageable);
		
		Page<BrandResponse> brandResponse = brandPage.map(brandMapper::toDTO);

		return PageResponseMapper.fromPage(brandResponse, sortBy, sortDir);
	}

	@Override
	public PageResponse<BrandResponse> searchBrands(String keyword, Integer pageNo, Integer pageSize, String sortBy,
			String sortDir, String status) {
		Pageable pageable = PageableUtil.createPageable(pageNo, pageSize, sortBy, sortDir);
		Page<Brand> brandPage = null;
		
		if(status.equals("active"))
			brandPage = brandRepository.searchBrands(keyword, true, pageable);
		else if(status.equals("inactive"))
			brandPage = brandRepository.searchBrands(keyword, false, pageable);
		else 
			brandPage = brandRepository.searchBrands(keyword, null, pageable);
		
		Page<BrandResponse> brandResponse = brandPage.map(brandMapper::toDTO);
		return PageResponseMapper.fromPage(brandResponse, sortBy, sortDir);
	}

	@Override
	public void activateBrand(Long id) {
		Brand existingBrand = getExistingBrand(id);
		if (existingBrand.getStatus())
			throw new ResourceStateException("Brand already activated!");

		existingBrand.setStatus(true);
		brandRepository.save(existingBrand);
	}

	@Override
	public void deactivateBrand(Long id) {
		Brand existingBrand = getExistingBrand(id);
		if (!existingBrand.getStatus())
			throw new ResourceStateException("Brand already deactivated!");

		existingBrand.setStatus(false);
		brandRepository.save(existingBrand);
	}

	@Override
	public void deleteBrand(Long id) {
		getExistingBrand(id);
		brandRepository.deleteById(id);
	}

	@Override
	public PageResponse<BrandResponse> getActiveBrands(Integer pageNo, Integer pageSize, String sortBy,
			String sortDir) {

		Pageable pageable = PageableUtil.createPageable(pageNo, pageSize, sortBy, sortDir);
		Page<Brand> page = brandRepository.findByStatusTrue(pageable);
		Page<BrandResponse> pageResponse = page.map(brandMapper::toDTO);
		return PageResponseMapper.fromPage(pageResponse, sortBy, sortDir);
	}

	private Brand getExistingBrand(Long brandId) {
		return brandRepository.findById(brandId)
				.orElseThrow(() -> new ResourceNotFoundException("Brand not found with id : [" + brandId + "]"));
	}

}
