package com.employee.apps.service;

import com.employee.apps.exception.ResourceNotFoundException;
import com.employee.apps.model.Employee;
import com.employee.apps.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);

    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee not found with id: " + id));
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
        Employee employeedetails =getEmployeeById(id);

        employeedetails.setName(employee.getName());
        employeedetails.setAge(employee.getAge());
        employeedetails.setEmail(employee.getEmail());
        employeedetails.setDepartment(employee.getDepartment());
        return employeeRepository.save(employeedetails);
    }
}
