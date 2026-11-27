package org.example.test.service;

import org.example.test.dto.EmployeeRequest;
import org.example.test.dto.EmployeeResponse;
import org.example.test.dto.EmployeeUpdateRequest;

import java.util.List;

public interface EmployeeService {

    List<EmployeeResponse> findAll();

    EmployeeResponse findById(Long id);

    List<EmployeeResponse> create(List<EmployeeRequest> requests);

    EmployeeResponse update(Long id, EmployeeUpdateRequest request);

    void delete(Long id);

    List<EmployeeResponse> searchByName(String name);
}
