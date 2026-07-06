package com.pradeeksha.employeemanagement.controller;

import com.pradeeksha.employeemanagement.exception.EmployeeNotFoundException;
import com.pradeeksha.employeemanagement.model.Employee;
import com.pradeeksha.employeemanagement.repository.EmployeeRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	private final EmployeeRepository employeeRepository;

	public EmployeeController(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	@PostMapping
	public ResponseEntity<Employee> createEmployee(@Valid @RequestBody Employee employee) {
		Employee savedEmployee = employeeRepository.save(employee);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);
	}

	@GetMapping
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}

	@GetMapping("/{id}")
	public Employee getEmployeeById(@PathVariable Long id) {
		return employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException(id));
	}

	@PutMapping("/{id}")
	public Employee updateEmployee(@PathVariable Long id, @Valid @RequestBody Employee updatedEmployee) {
		return employeeRepository.findById(id)
				.map(employee -> {
					employee.setName(updatedEmployee.getName());
					employee.setEmail(updatedEmployee.getEmail());
					employee.setDepartment(updatedEmployee.getDepartment());
					employee.setJobTitle(updatedEmployee.getJobTitle());
					return employeeRepository.save(employee);
				})
				.orElseThrow(() -> new EmployeeNotFoundException(id));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Map<String, String>> deleteEmployee(@PathVariable Long id) {
		if (!employeeRepository.existsById(id)) {
			throw new EmployeeNotFoundException(id);
		}
		employeeRepository.deleteById(id);
		return ResponseEntity.ok(Map.of("message", "Employee with id " + id + " deleted successfully"));
	}

}
