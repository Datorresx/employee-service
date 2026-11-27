package org.example.test.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import org.example.test.model.Sex;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.example.test.constant.ApiConstants.DATE_FORMAT;
import static org.example.test.constant.ApiConstants.DATE_TIME_FORMAT;

public record EmployeeResponse(
        Long id,
        String firstName,
        String middleName,
        String paternalLastName,
        String maternalLastName,
        Integer age,
        Sex sex,

        @Schema(type = "string", example = "15-03-1990")
        @JsonFormat(pattern = DATE_FORMAT)
        LocalDate birthDate,

        String position,

        @Schema(type = "string", example = "27-11-2026 10:30:00")
        @JsonFormat(pattern = DATE_TIME_FORMAT)
        LocalDateTime createdAt,

        Boolean active
) {
}
