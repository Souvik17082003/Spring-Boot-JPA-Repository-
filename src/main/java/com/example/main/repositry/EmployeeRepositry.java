package com.example.main.repositry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.main.entity.Employee;

@Repository
public interface EmployeeRepositry extends JpaRepository<Employee, Long> {

}
