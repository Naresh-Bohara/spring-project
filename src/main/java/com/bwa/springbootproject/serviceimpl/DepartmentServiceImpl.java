package com.bwa.springbootproject.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bwa.springbootproject.model.Department;
import com.bwa.springbootproject.repository.DepartmentRepository;
import com.bwa.springbootproject.service.DepartmentService;

@Service
public class DepartmentServiceImpl implements DepartmentService {
	
	@Autowired
	private DepartmentRepository deptRepo;

	@Override
	public void addDept(Department d) {
		deptRepo.save(d);
		
	}

	@Override
	public void deleteDept(int id) {
		deptRepo.deleteById(id);
		
	}

	@Override
	public void updateDept(Department d) {
		deptRepo.save(d);
		
	}

	@Override
	public Department getDeptById(int id) {
		return deptRepo.findById(id).get();
	}

	@Override
	public List<Department> getAllDepts() {

		return deptRepo.findAll();
	}

}
