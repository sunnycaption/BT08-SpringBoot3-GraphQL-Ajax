package vn.iotstar.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import vn.iotstar.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

	// Tat ca product sap xep gia tu thap den cao
	List<Product> findAllByOrderByPriceAsc();

	// Tat ca product cua 1 category
	List<Product> findByCategoryIdOrderByPriceAsc(Long categoryId);

	// Tim kiem + phan trang
	Page<Product> findByTitleContainingIgnoreCase(String keyword, Pageable pageable);
}
