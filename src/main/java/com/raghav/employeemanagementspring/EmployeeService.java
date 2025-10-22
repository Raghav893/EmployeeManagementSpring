package com.raghav.employeemanagementspring;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public void add(Employee e) {
        repo.addEmployee(e);
    }

    public List<Employee> getAll() {
        return repo.getAllEmployees();
    }

    public Employee getById(int id) {
        return repo.getEmployeeById(id);
    }

    public void update(Employee e) {
        repo.updateEmployee(e);
    }

    public void delete(int id) {
        repo.deleteEmployee(id);
    }
}
