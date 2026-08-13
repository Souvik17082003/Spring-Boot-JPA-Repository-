package com.example.main.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.main.entity.Employee;
import com.example.main.service.EmployeeService;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

	private EmployeeService service;

	public EmployeeController(EmployeeService service) {
		this.service = service;
	}


	@PostMapping("/create")
	public ResponseEntity<String> creaEmpl(@RequestBody Employee emp) {
		service.createEmploye(emp);
		return ResponseEntity.ok("Created Successful");
	}

	
	@GetMapping("/get/{id}")
	public ResponseEntity<Employee> getEmp(@PathVariable Long id) {
		Employee emp = service.fetchEmp(id);
		return ResponseEntity.ok(emp);
	}


	@PutMapping("/update/{id}")
	public ResponseEntity<String> updateEmp(@RequestBody Employee employee, @PathVariable Long id) {
		service.updateEmploye(employee, id);
		return ResponseEntity.ok("Updated Successful");
	}

	@GetMapping("/all")
	public ResponseEntity<List<Employee>> getAllEmp() {
		List<Employee> employees = service.fetchAllEmp();
		return ResponseEntity.ok(employees);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteEmp(@PathVariable Long id) {
		service.deleteEmployee(id);
		return ResponseEntity.ok("Deleted Successful");
	}
}
