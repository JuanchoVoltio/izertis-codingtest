package com.izertis.codingtest.application.util;

import java.util.regex.Pattern;

public class DataValidator {
    private static final int MIN_PASSWORD_LENGTH = 8;
    private static final int MAX_FEDERATION_LENGTH = 8;

    public static boolean isAValidEmail(String email){
        String regex = "^(.+)@(\\S+)$";

        return email != null && Pattern.compile(regex).matcher(email).matches();
    }

    public static boolean isAValidPassword(String password) {
        return password != null && password.length() >= MIN_PASSWORD_LENGTH;
    }

    public static boolean isAValidFederationName(String federation) {
        return federation != null && federation.length() <= MAX_FEDERATION_LENGTH;
    }
}
