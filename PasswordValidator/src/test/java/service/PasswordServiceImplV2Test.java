package service;

import exception.ValidationException;
import junit.framework.TestCase;
import org.junit.Test;

import static org.junit.Assert.assertThrows;

public class PasswordServiceImplV2Test extends TestCase {
    PasswordService validator = new PasswordServiceImpl(); // replace with your actual class name

    @Test
    void testNullPasswordThrowsException() {
        ValidationException exception = assertThrows(ValidationException.class, () -> {
            validator.validatePassword(null);
        });
        assertEquals("password should not be null", exception.getMessage());
    }

    @Test
    void testShortPasswordThrowsException() {
        ValidationException exception = assertThrows(ValidationException.class, () -> {
            validator.validatePassword("Ab1"); // only 3 characters
        });
        assertEquals("password should be larger than 8 chars", exception.getMessage());
    }

    @Test
    void testPasswordMissingConditionsThrowsException() {
        ValidationException exception = assertThrows(ValidationException.class, () -> {
            validator.validatePassword("abcdefghij"); // only lowercase
        });
        assertEquals("Password should have combination of uppercase, lowercase and number", exception.getMessage());
    }

    @Test
    void testPasswordWithOnlyTwoConditionsThrowsException() {
        ValidationException exception = assertThrows(ValidationException.class, () -> {
            validator.validatePassword("abcdefgh1"); // lowercase + number, no uppercase
        });
        assertEquals("Password should have combination of uppercase, lowercase and number", exception.getMessage());
    }
}