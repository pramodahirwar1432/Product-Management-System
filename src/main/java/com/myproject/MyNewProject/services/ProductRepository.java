package com.myproject.MyNewProject.services;

import com.myproject.MyNewProject.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
