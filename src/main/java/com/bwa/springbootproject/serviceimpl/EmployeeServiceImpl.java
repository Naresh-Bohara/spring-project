package com.bwa.springbootproject.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bwa.springbootproject.model.Employee;
import com.bwa.springbootproject.repository.EmployeeRepository;
import com.bwa.springbootproject.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private EmployeeRepository empRepo;
	
	
	@Override
	public void addEmp(Employee emp) {
		empRepo.save(emp);
	}

	@Override
	public void deleteEmp(long id) {
		empRepo.deleteById(id);
	}

	@Override
	public void updateEmp(Employee emp) {
		empRepo.save(emp);
	}

	@Override
	public Employee getEmpById(long id) {
		return empRepo.findById(id).get();
	}

	@Override
	public List<Employee> getAllEmps() {
		return empRepo.findAll();
	}

}
