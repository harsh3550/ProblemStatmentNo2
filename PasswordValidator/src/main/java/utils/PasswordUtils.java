package utils;

public class PasswordUtils {
    public static boolean isHasUppercase(String password) {
        boolean hasUppercase = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUppercase = true;
                break;
            }
        }
        return hasUppercase;
    }
    public static boolean hasLowercase(String password) {
        boolean hasLowercase = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasLowercase = true;
                break;
            }
        }
        return hasLowercase;
    }
    public static boolean hasNumber(String password) {
        boolean hasNumber = false;
        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) {
                hasNumber = true;
                break;
            }
        }
        return hasNumber;
    }
}
