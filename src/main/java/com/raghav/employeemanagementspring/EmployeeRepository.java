package com.raghav.employeemanagementspring;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class EmployeeRepository {

    private final JdbcTemplate jdbcTemplate;

    public EmployeeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Employee> mapper = (rs, rowNum) -> new Employee(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("department"),
            rs.getInt("salary")
    );

    public void addEmployee(Employee emp) {
        String sql = "INSERT INTO employee (name, email, department, salary) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, emp.getName(), emp.getEmail(), emp.getDepartment(), emp.getSalary());
    }

    public List<Employee> getAllEmployees() {
        String sql = "SELECT * FROM employee";
        return jdbcTemplate.query(sql, mapper);
    }

    public Employee getEmployeeById(int id) {
        String sql = "SELECT * FROM employee WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, mapper, id);
    }

    public void updateEmployee(Employee emp) {
        String sql = "UPDATE employee SET name = ?, email = ?, department = ?, salary = ? WHERE id = ?";
        jdbcTemplate.update(sql, emp.getName(), emp.getEmail(), emp.getDepartment(), emp.getSalary(), emp.getId());
    }

    public void deleteEmployee(int id) {
        String sql = "DELETE FROM employee WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
