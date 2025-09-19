package service;

import exception.ValidationException;
import junit.framework.TestCase;
import org.junit.Test;

import static org.junit.Assert.assertThrows;

public class PasswordServiceImplTest extends TestCase {
    private final PasswordService validator = new PasswordServiceImplV2(); // Replace with your actual class

    @Test
    void testPasswordIsNull() {
        ValidationException ex = assertThrows(ValidationException.class, () -> {
            validator.validatePassword(null);
        });
        assertEquals("password should not be null", ex.getMessage());
    }

    @Test
    void testPasswordTooShort() {
        ValidationException ex = assertThrows(ValidationException.class, () -> {
            validator.validatePassword("Ab1"); // length < 9
        });
        assertEquals("password should be larger than 8 chars", ex.getMessage());
    }

    @Test
    void testPasswordMissingUppercase() {
        ValidationException ex = assertThrows(ValidationException.class, () -> {
            validator.validatePassword("abc123def"); // no uppercase
        });
        assertEquals("Password should have one uppercase letter at least", ex.getMessage());
    }

    @Test
    void testPasswordMissingLowercase() {
        ValidationException ex = assertThrows(ValidationException.class, () -> {
            validator.validatePassword("ABC123DEF"); // no lowercase
        });
        assertEquals("Password should have one lowercase letter at least", ex.getMessage());
    }

    @Test
    void testPasswordMissingNumber() {
        ValidationException ex = assertThrows(ValidationException.class, () -> {
            validator.validatePassword("Abcdefghi"); // no digit
        });
        assertEquals("Password should have one number at least", ex.getMessage());
    }
    

}