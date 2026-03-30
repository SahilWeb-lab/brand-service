package com.micro.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.micro.model.Brand;

public interface BrandRepository extends JpaRepository<Brand, Long> {

	@Query("""
			   SELECT b FROM Brand b
			   WHERE 
			       (
			           LOWER(b.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
			           OR LOWER(b.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
			       )
			       AND (:status IS NULL OR b.status = :status)
			""")
			Page<Brand> searchBrands(
			        @Param("keyword") String keyword,
			        @Param("status") Boolean status,
			        Pageable pageable
			);
	
	Page<Brand> findByStatusTrue(Pageable pageable);
	
	Page<Brand> findByStatusFalse(Pageable pageable);
	
	Optional<Brand> findByIdAndStatusTrue(Long brandId);

}
