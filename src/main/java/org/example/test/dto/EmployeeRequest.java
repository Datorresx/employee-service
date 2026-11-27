package org.example.test.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import org.example.test.model.Sex;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.time.LocalDate;

import static org.example.test.constant.ApiConstants.DATE_FORMAT;
import static org.example.test.constant.ValidationConstants.*;

public record EmployeeRequest(

        @Schema(example = "Juan")
        @NotBlank(message = REQUIRED)
        @Size(max = NAME_MAX_LENGTH, message = INVALID_LENGTH)
        @Pattern(regexp = NAME_PATTERN, message = INVALID_NAME)
        String firstName,

        @Schema(example = "Carlos")
        @Size(max = NAME_MAX_LENGTH, message = INVALID_LENGTH)
        @Pattern(regexp = NAME_PATTERN, message = INVALID_NAME)
        String middleName,

        @Schema(example = "Pérez")
        @NotBlank(message = REQUIRED)
        @Size(max = NAME_MAX_LENGTH, message = INVALID_LENGTH)
        @Pattern(regexp = NAME_PATTERN, message = INVALID_NAME)
        String paternalLastName,

        @Schema(example = "López")
        @Size(max = NAME_MAX_LENGTH, message = INVALID_LENGTH)
        @Pattern(regexp = NAME_PATTERN, message = INVALID_NAME)
        String maternalLastName,

        @Schema(example = "34")
        @NotNull(message = REQUIRED)
        @Min(value = MIN_AGE, message = INVALID_AGE)
        @Max(value = MAX_AGE, message = INVALID_AGE)
        Integer age,

        @NotNull(message = REQUIRED)
        Sex sex,

        @Schema(type = "string", example = "15-03-1990")
        @NotNull(message = REQUIRED)
        @Past(message = INVALID_BIRTH_DATE)
        @JsonFormat(pattern = DATE_FORMAT)
        LocalDate birthDate,

        @Schema(example = "Backend Developer")
        @NotBlank(message = REQUIRED)
        @Size(max = POSITION_MAX_LENGTH, message = INVALID_LENGTH)
        String position,

        @Schema(description = "Defaults to true when not sent", example = "true")
        Boolean active
) {
}
