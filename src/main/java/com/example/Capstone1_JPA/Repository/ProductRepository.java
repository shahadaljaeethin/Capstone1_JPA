package com.example.Capstone1_JPA.Repository;

import com.example.Capstone1_JPA.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer> {
}
