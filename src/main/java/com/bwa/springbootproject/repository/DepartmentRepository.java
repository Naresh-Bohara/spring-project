package com.bwa.springbootproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bwa.springbootproject.model.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
	
}
