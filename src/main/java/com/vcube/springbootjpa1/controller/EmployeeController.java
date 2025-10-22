package com.vcube.springbootjpa1.controller;

import java.util.List;

import javax.management.relation.RoleNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.vcube.springbootjpa1.model.Employee;
import com.vcube.springbootjpa1.repo.EmployeeRepo;

@RestController
@RequestMapping("api/v1")
public class EmployeeController {

	@Autowired
	private EmployeeRepo employeeRepo;

	// ✅ Add this method here
	@GetMapping("/")
	public String home() {
		return "✅ Welcome to Employee API — Application is Running Successfully!";
	}

	// Existing code below ...

	// Get all employees
	@GetMapping("/getEmplist")
	public List<Employee> getEmployeeDetails() {
		return employeeRepo.findAll();
	}

	// Get employee by ID
	@GetMapping("/getEmp/{id}")
	public Employee getEmployee(@PathVariable("id") int id) {
		return employeeRepo.findById(id).orElseThrow();
	}

	// Get employee by first name
	@GetMapping("/getEmpByName/{fname}")
	public Employee getEmployeeByFirstName(@PathVariable("fname") String fname) throws RoleNotFoundException {
		Employee emp = employeeRepo.findByFirstname(fname);
		if (emp == null) {
			throw new RoleNotFoundException("Employee not found with first name: " + fname);
		}
		return emp;
	}

	// Insert new employee
	@PostMapping("/insertEmp")
	@ResponseStatus(HttpStatus.CREATED)
	public Employee insertEmployee(@RequestBody Employee emp) {
		return employeeRepo.save(emp);
	}
}
