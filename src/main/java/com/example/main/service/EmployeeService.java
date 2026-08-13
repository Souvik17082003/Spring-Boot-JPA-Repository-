package com.example.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.main.entity.Employee;
import com.example.main.repositry.EmployeeRepositry;

@Service
public class EmployeeService {

	private EmployeeRepositry employeeRepositry;

	public EmployeeService(EmployeeRepositry employeeRepositry) {
		this.employeeRepositry = employeeRepositry;
	}

	// Create employee
	public void createEmploye(Employee emp) {
		employeeRepositry.save(emp);
	}

	// Fetch employee by id
	public Employee fetchEmp(Long id) {
		Optional<Employee> empOptional = employeeRepositry.findById(id);
		return empOptional.orElseThrow(
				() -> new RuntimeException("The employee with id " + id + " is not found"));
	}

	// Update employee
	public Employee updateEmploye(Employee employee, Long id) {
		Optional<Employee> empOpti = employeeRepositry.findById(id);
		Employee emp = empOpti.orElseThrow(
				() -> new RuntimeException("Employee with id " + id + " is not found"));

		emp.setName(employee.getName());
		emp.setEmail(employee.getEmail());
		emp.setDepartment(employee.getDepartment());
		emp.setSalary(employee.getSalary());

		return employeeRepositry.save(emp);
	}

	// Fetch all employees (paginated & sorted)
	public List<Employee> fetchAllEmp() {
		// Sort by "name" and "department" — must match the entity field names (camelCase)
		Sort sort = Sort.by("name").and(Sort.by("department"));
		Pageable pageable = PageRequest.of(0, 4, sort);
		Page<Employee> emplist = employeeRepositry.findAll(pageable);

		for (Employee e : emplist.getContent()) {
			System.out.println(e);
		}
		return emplist.getContent();
	}

	// Delete employee
	public void deleteEmployee(Long id) {
		Optional<Employee> Opemp = employeeRepositry.findById(id);
		Employee employee = Opemp.orElseThrow(
				() -> new RuntimeException("Employee with id " + id + " is not found"));
		employeeRepositry.delete(employee);
	}
}
