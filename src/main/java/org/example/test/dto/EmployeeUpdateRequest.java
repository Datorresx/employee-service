package org.example.test.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import org.example.test.model.Sex;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Past;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.time.LocalDate;

import static org.example.test.constant.ApiConstants.DATE_FORMAT;
import static org.example.test.constant.ValidationConstants.*;

/**
 * Only the fields sent in the request are updated, null values are ignored.
 */
public record EmployeeUpdateRequest(

        @Schema(example = "Juan")
        @Size(min = 1, max = NAME_MAX_LENGTH, message = INVALID_LENGTH)
        @Pattern(regexp = NAME_PATTERN, message = INVALID_NAME)
        String firstName,

        @Size(min = 1, max = NAME_MAX_LENGTH, message = INVALID_LENGTH)
        @Pattern(regexp = NAME_PATTERN, message = INVALID_NAME)
        String middleName,

        @Size(min = 1, max = NAME_MAX_LENGTH, message = INVALID_LENGTH)
        @Pattern(regexp = NAME_PATTERN, message = INVALID_NAME)
        String paternalLastName,

        @Size(min = 1, max = NAME_MAX_LENGTH, message = INVALID_LENGTH)
        @Pattern(regexp = NAME_PATTERN, message = INVALID_NAME)
        String maternalLastName,

        @Min(value = MIN_AGE, message = INVALID_AGE)
        @Max(value = MAX_AGE, message = INVALID_AGE)
        Integer age,

        Sex sex,

        @Schema(type = "string", example = "15-03-1990")
        @Past(message = INVALID_BIRTH_DATE)
        @JsonFormat(pattern = DATE_FORMAT)
        LocalDate birthDate,

        @Schema(example = "Tech Lead")
        @Size(min = 1, max = POSITION_MAX_LENGTH, message = INVALID_LENGTH)
        String position,

        Boolean active
) {
}
