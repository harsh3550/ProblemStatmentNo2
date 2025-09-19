package service;

import exception.ValidationException;
import utils.PasswordUtils;

public class PasswordServiceImplV2 implements PasswordService{
    public void validatePassword(String password) {
        if (password == null) {
            throw new ValidationException("password should not be null");
        }

        if (password.length() <= 8) {
            throw new ValidationException("password should be larger than 8 chars");
        }

        int conditionMet = 1;
        if (PasswordUtils.isHasUppercase(password)) {
            conditionMet++;
        }
        if (PasswordUtils.hasLowercase(password)) {
            conditionMet++;
        }
        if (PasswordUtils.hasNumber(password)) {
            conditionMet++;
        }
        if (conditionMet < 3) {
            throw new ValidationException("Password should have combination of uppercase, lowercase and number");
        }
    }
}
