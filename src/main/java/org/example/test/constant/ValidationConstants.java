package org.example.test.constant;

public final class ValidationConstants {

    public static final String NAME_PATTERN = "^[\\p{L} ]+$";
    public static final int NAME_MAX_LENGTH = 50;
    public static final int POSITION_MAX_LENGTH = 100;
    public static final int MIN_AGE = 18;
    public static final int MAX_AGE = 100;

    public static final String REQUIRED = "is required";
    public static final String INVALID_NAME = "must contain only letters and spaces";
    public static final String INVALID_LENGTH = "must have between {min} and {max} characters";
    public static final String INVALID_AGE = "must be between " + MIN_AGE + " and " + MAX_AGE;
    public static final String INVALID_BIRTH_DATE = "must be a past date";

    private ValidationConstants() {
    }
}
