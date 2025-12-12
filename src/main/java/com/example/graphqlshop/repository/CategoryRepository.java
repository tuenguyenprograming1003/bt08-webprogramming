package com.example.graphqlshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.graphqlshop.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
