package com.bwa.springbootproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bwa.springbootproject.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}
