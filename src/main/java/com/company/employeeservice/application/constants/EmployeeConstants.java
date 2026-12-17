package com.company.employeeservice.application.constants;

public final class EmployeeConstants {
    public static final String DATE_FORMAT_DD_MM_YYYY = "dd-MM-yyyy";
    public static final int MIN_EMPLOYEE_AGE = 18;
    public static final int MAX_EMPLOYEE_AGE = 90;
    public static final String HEADER_CORRELATION_ID = "X-Correlation-Id";

    private EmployeeConstants(){
        throw new UnsupportedOperationException("Constants class not initializable");
    }
}