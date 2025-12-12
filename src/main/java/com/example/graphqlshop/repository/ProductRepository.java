package com.example.graphqlshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.graphqlshop.model.Product;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
	List<Product> findAllByOrderByPriceAsc();
	List<Product> findByCategoriesId(Long categoryId);
}