package com.redis.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.redis.entity.Employee;
import com.redis.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository empRepo;

    // ✅ CREATE: Add to cache after saving
    @CachePut(value = "employee", key = "#result.id")
    public Employee create(Employee employee) {
        return empRepo.save(employee);
    }

    // ✅ UPDATE: Update cache entry for this employee ID
    @CachePut(value = "employee", key = "#employee.id")
    public Employee update(Employee employee) {
        Optional<Employee> optional = empRepo.findById(employee.getId());
        Employee emp = optional.orElseThrow(() -> new RuntimeException("Employee not found"));
        emp.setName(employee.getName());
        return empRepo.save(emp);
    }

    // ✅ DELETE: Remove from cache
    @CacheEvict(value = "employee", key = "#employee.id")
    public Employee delete(Employee employee) {
        empRepo.delete(employee);
        return employee;
    }

    // ✅ READ: Cache all employees (no key needed, single entry)
    @Cacheable(value = "employees")  // note plural cache name
    public List<Employee> findAllEmployess() {
        return empRepo.findAll();
    }

    // ✅ READ: Cache by employee ID
    @Cacheable(value = "employee", key = "#id")
    public Optional<Employee> findById(Integer id) {
        return empRepo.findById(id);
    }
}
