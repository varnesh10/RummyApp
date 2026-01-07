package com.rummy.app.Utility;

import java.util.regex.Pattern;

public class ValidationHelper {

    // Regex patterns
    private static final String EMAIL_REGEX = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$";
    private static final String MOBILE_REGEX = "^[0-9]{10}$";
    private static final String USERNAME_REGEX = "^[a-zA-Z0-9_]{3,15}$"; // 3-15 chars
    private static final String PASSWORD_REGEX = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{6,20}$";

    // Validate Email
    public static boolean isValidEmail(String email) {
        return email != null && Pattern.matches(EMAIL_REGEX, email);
    }

    // Validate Mobile
    public static boolean isValidMobile(String mobile) {
        return mobile != null && Pattern.matches(MOBILE_REGEX, mobile);
    }

    // Validate Username
    public static boolean isValidUsername(String username) {
        return username != null && Pattern.matches(USERNAME_REGEX, username);
    }

    // Validate Password (at least 1 upper, 1 lower, 1 digit, length 6-20)
    public static boolean isValidPassword(String password) {
        return password != null && Pattern.matches(PASSWORD_REGEX, password);
    }
}
