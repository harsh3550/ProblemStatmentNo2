package service;

import exception.ValidationException;
import utils.PasswordUtils;

public class PasswordServiceImpl implements PasswordService {
    public void validatePassword(String password)  {

        if (password == null) {
            throw new ValidationException("password should not be null");
        }

        if (password.length() <= 8) {
            throw new ValidationException("password should be larger than 8 chars");
        }

        if (!PasswordUtils.isHasUppercase(password)) {
            throw new ValidationException("Password should have one uppercase letter at least");
        }

        if (!PasswordUtils.hasLowercase(password)) {
            throw new ValidationException("Password should have one lowercase letter at least");
        }

        if (!PasswordUtils.hasNumber(password)) {
            throw new ValidationException("Password should have one number at least");
        }
    }
}