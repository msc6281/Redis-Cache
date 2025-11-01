package com.redis.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.redis.entity.Employee;
import com.redis.service.EmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	private EmployeeService empService;
	
	@PostMapping("/create")
	public Employee create(@RequestBody Employee employee) {
		return empService.create(employee);
	}
	
	@PutMapping("/update")
	public Employee update(@RequestBody Employee employee) {
		return empService.update(employee);
	}
	
	@DeleteMapping("/delete")
	public Employee delete(@RequestBody Employee employee) {
		return empService.delete(employee);
	}
	
	@GetMapping("/getAllEmployees")
	public List<Employee>findAllEmployees(Employee employee){
		return empService.findAllEmployess();
	}
	
	@GetMapping("/getEmployee/{id}")
	public Optional<Employee> getEmployeeById(@PathVariable Integer id) {
		return empService.findById(id);
	}
}
