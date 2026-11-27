package org.example.test.mapper;

import org.example.test.dto.EmployeeRequest;
import org.example.test.dto.EmployeeResponse;
import org.example.test.dto.EmployeeUpdateRequest;
import org.example.test.model.Employee;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeRequest request) {
        Employee employee = new Employee();
        employee.setFirstName(request.firstName());
        employee.setMiddleName(request.middleName());
        employee.setPaternalLastName(request.paternalLastName());
        employee.setMaternalLastName(request.maternalLastName());
        employee.setAge(request.age());
        employee.setSex(request.sex());
        employee.setBirthDate(request.birthDate());
        employee.setPosition(request.position());
        employee.setActive(Optional.ofNullable(request.active()).orElse(Boolean.TRUE));
        return employee;
    }

    public EmployeeResponse toResponse(Employee employee) {
        return new EmployeeResponse(
                employee.getId(),
                employee.getFirstName(),
                employee.getMiddleName(),
                employee.getPaternalLastName(),
                employee.getMaternalLastName(),
                employee.getAge(),
                employee.getSex(),
                employee.getBirthDate(),
                employee.getPosition(),
                employee.getCreatedAt(),
                employee.getActive()
        );
    }

    public void updateEntity(EmployeeUpdateRequest request, Employee employee) {
        Optional.ofNullable(request.firstName()).ifPresent(employee::setFirstName);
        Optional.ofNullable(request.middleName()).ifPresent(employee::setMiddleName);
        Optional.ofNullable(request.paternalLastName()).ifPresent(employee::setPaternalLastName);
        Optional.ofNullable(request.maternalLastName()).ifPresent(employee::setMaternalLastName);
        Optional.ofNullable(request.age()).ifPresent(employee::setAge);
        Optional.ofNullable(request.sex()).ifPresent(employee::setSex);
        Optional.ofNullable(request.birthDate()).ifPresent(employee::setBirthDate);
        Optional.ofNullable(request.position()).ifPresent(employee::setPosition);
        Optional.ofNullable(request.active()).ifPresent(employee::setActive);
    }
}
