package org.example.test.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.test.dto.EmployeeRequest;
import org.example.test.dto.EmployeeResponse;
import org.example.test.dto.EmployeeUpdateRequest;
import org.example.test.exception.EmployeeNotFoundException;
import org.example.test.mapper.EmployeeMapper;
import org.example.test.model.Employee;
import org.example.test.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public List<EmployeeResponse> findAll() {
        return toResponseList(employeeRepository.findAll());
    }

    @Override
    public EmployeeResponse findById(Long id) {
        return employeeMapper.toResponse(getEmployee(id));
    }

    @Override
    @Transactional
    public List<EmployeeResponse> create(List<EmployeeRequest> requests) {
        List<Employee> employees = requests.stream()
                .map(employeeMapper::toEntity)
                .collect(Collectors.toList());

        List<Employee> saved = employeeRepository.saveAll(employees);
        log.info("{} employee(s) created", saved.size());
        return toResponseList(saved);
    }

    @Override
    @Transactional
    public EmployeeResponse update(Long id, EmployeeUpdateRequest request) {
        Employee employee = getEmployee(id);
        employeeMapper.updateEntity(request, employee);

        Employee updated = employeeRepository.save(employee);
        log.info("Employee {} updated", id);
        return employeeMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Employee employee = getEmployee(id);
        employeeRepository.delete(employee);
        log.info("Employee {} deleted", id);
    }

    @Override
    public List<EmployeeResponse> searchByName(String name) {
        return toResponseList(employeeRepository.searchByName(name.trim()));
    }

    private Employee getEmployee(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    private List<EmployeeResponse> toResponseList(List<Employee> employees) {
        return employees.stream()
                .map(employeeMapper::toResponse)
                .collect(Collectors.toList());
    }
}
