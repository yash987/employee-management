
package com.example.employeemanagement.service;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    private Employee employee;

    @BeforeEach
    void setUp() {
        employee = new Employee();
        employee.setId(1L);
        employee.setFirstName("Yash");
        employee.setLastName("Gandhi");
        employee.setEmail("yash@example.com");
        employee.setDepartment("DevOps");
        employee.setSalary(new BigDecimal("65000"));
    }

    @Test
    void shouldCreateEmployee() {
        when(employeeRepository.save(any(Employee.class)))
                .thenReturn(employee);

        Employee result = employeeService.createEmployee(employee);

        assertEquals("Yash", result.getFirstName());
        assertEquals("yash@example.com", result.getEmail());

        verify(employeeRepository).save(employee);
    }

    @Test
    void shouldGetAllEmployees() {
        when(employeeRepository.findAll())
                .thenReturn(List.of(employee));

        List<Employee> result = employeeService.getAllEmployees();

        assertEquals(1, result.size());
        assertEquals("Yash", result.get(0).getFirstName());
    }

    @Test
    void shouldGetEmployeeById() {
        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        Employee result = employeeService.getEmployeeById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Yash", result.getFirstName());
    }

    @Test
    void shouldUpdateEmployee() {
        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        when(employeeRepository.save(any(Employee.class)))
                .thenReturn(employee);

        Employee updatedDetails = new Employee();
        updatedDetails.setFirstName("Yash");
        updatedDetails.setLastName("Gandhi");
        updatedDetails.setEmail("yash@example.com");
        updatedDetails.setDepartment("Cloud DevOps");
        updatedDetails.setSalary(new BigDecimal("75000"));

        Employee result =
                employeeService.updateEmployee(1L, updatedDetails);

        assertEquals("Cloud DevOps", result.getDepartment());
        assertEquals(new BigDecimal("75000"), result.getSalary());

        verify(employeeRepository).save(employee);
    }

    @Test
    void shouldDeleteEmployee() {
        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        employeeService.deleteEmployee(1L);

        verify(employeeRepository).delete(employee);
    }
}
