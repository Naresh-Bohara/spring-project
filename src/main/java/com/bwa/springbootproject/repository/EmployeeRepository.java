package com.bwa.springbootproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bwa.springbootproject.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
