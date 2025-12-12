package EmployeeManagement.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import EmployeeManagement.demo.model.Employee;
import EmployeeManagement.demo.repo.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository repo;
	
	public Employee addEmployee(Employee e) {
		return repo.save(e);
	}
	
	public List<Employee> findAllEmployees() {
		return repo.findAll();
	}
	
	public Optional<Employee> findEmployeeById(Long id) {
		return repo.findById(id);
	}
	
	public void deleteEmployeeById(Long id) {
		repo.deleteById(id);
	}
	
}
