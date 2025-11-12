package com.bwa.springbootproject.service;

import java.util.List;

import com.bwa.springbootproject.model.Department;

public interface DepartmentService {
	void addDept(Department d);
	void deleteDept(int id);
	void updateDept(Department d);
	Department getDeptById(int id);
	List<Department> getAllDepts();
	
}
