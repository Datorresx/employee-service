package org.example.test.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.test.dto.EmployeeRequest;
import org.example.test.dto.EmployeeResponse;
import org.example.test.dto.EmployeeUpdateRequest;
import org.example.test.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

import static org.example.test.constant.ApiConstants.EMPLOYEES_PATH;
import static org.example.test.constant.ApiConstants.ID_PATH;
import static org.example.test.constant.ApiConstants.SEARCH_PATH;

@Validated
@RestController
@RequestMapping(EMPLOYEES_PATH)
@RequiredArgsConstructor
@Tag(name = "Employees", description = "Employee management operations")
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    @Operation(summary = "List all employees")
    public ResponseEntity<List<EmployeeResponse>> findAll() {
        return ResponseEntity.ok(employeeService.findAll());
    }

    @GetMapping(ID_PATH)
    @Operation(summary = "Get an employee by id")
    @ApiResponse(responseCode = "200", description = "Employee found")
    @ApiResponse(responseCode = "404", description = "Employee not found")
    public ResponseEntity<EmployeeResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Create one or more employees",
            description = "Accepts a single employee object or an array of employees")
    @ApiResponse(responseCode = "201", description = "Employees created")
    @ApiResponse(responseCode = "400", description = "Invalid request")
    public ResponseEntity<List<EmployeeResponse>> create(
            @RequestBody @NotEmpty List<@Valid EmployeeRequest> requests) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.create(requests));
    }

    @PutMapping(ID_PATH)
    @Operation(summary = "Update all or some fields of an employee")
    @ApiResponse(responseCode = "200", description = "Employee updated")
    @ApiResponse(responseCode = "400", description = "Invalid request")
    @ApiResponse(responseCode = "404", description = "Employee not found")
    public ResponseEntity<EmployeeResponse> update(@PathVariable Long id,
                                                   @RequestBody @Valid EmployeeUpdateRequest request) {
        return ResponseEntity.ok(employeeService.update(id, request));
    }

    @DeleteMapping(ID_PATH)
    @Operation(summary = "Delete an employee by id")
    @ApiResponse(responseCode = "204", description = "Employee deleted")
    @ApiResponse(responseCode = "404", description = "Employee not found")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(SEARCH_PATH)
    @Operation(summary = "Search employees by partial name",
            description = "Looks for the text in first name, middle name and both last names")
    public ResponseEntity<List<EmployeeResponse>> searchByName(@RequestParam @NotBlank String name) {
        return ResponseEntity.ok(employeeService.searchByName(name));
    }
}
