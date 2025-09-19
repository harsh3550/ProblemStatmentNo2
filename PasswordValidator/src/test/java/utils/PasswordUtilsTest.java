package utils;

import junit.framework.TestCase;
import org.junit.Test;


import static org.junit.Assert.assertThrows;

public class PasswordUtilsTest extends TestCase {
    @Test
    public void testHasLowercase_withLowercase() {
        assertTrue(PasswordUtils.hasLowercase("PassWord123"));
    }

    @Test
    public void testHasLowercase_noLowercase() {
        assertFalse(PasswordUtils.hasLowercase("PASSWORD123"));
    }

    @Test
    public void testHasLowercase_allLowercase() {
        assertTrue(PasswordUtils.hasLowercase("password"));
    }

    @Test
    public void testHasLowercase_emptyString() {
        assertFalse(PasswordUtils.hasLowercase(""));
    }

    @Test
    public void testHasLowercase_specialCharactersOnly() {
        assertFalse(PasswordUtils.hasLowercase("@#$%^&*"));
    }

    @Test
    public void testIsHasUppercase_withUppercase() {
        assertTrue(PasswordUtils.isHasUppercase("PassWord123"));
    }

    @Test
    public void testIsHasUppercase_allUppercase() {
        assertTrue(PasswordUtils.isHasUppercase("PASSWORD"));
    }

    @Test
    public void testIsHasUppercase_noUppercase() {
        assertFalse(PasswordUtils.isHasUppercase("password123"));
    }

    @Test
    public void testIsHasUppercase_singleUppercaseChar() {
        assertTrue(PasswordUtils.isHasUppercase("A"));
    }

    @Test
    public void testIsHasUppercase_singleLowercaseChar() {
        assertFalse(PasswordUtils.isHasUppercase("a"));
    }

    @Test
    void testHasNumberWithOnlyDigits() {
        assertTrue(PasswordUtils.hasNumber("12345"));
    }

    @Test
    void testHasNumberWithLettersAndDigits() {
        assertTrue(PasswordUtils.hasNumber("abc123"));
    }

    @Test
    void testHasNumberWithLettersOnly() {
        assertFalse(PasswordUtils.hasNumber("abcdef"));
    }

    @Test
    void testHasNumberWithSpecialCharactersOnly() {
        assertFalse(PasswordUtils.hasNumber("!@#$%"));
    }

    @Test
    void testHasNumberWithMixedCharacters() {
        assertTrue(PasswordUtils.hasNumber("passw0rd!"));
    }

    @Test
    void testHasNumberWithEmptyString() {
        assertFalse(PasswordUtils.hasNumber(""));
    }

    @Test
    void testHasNumberWithNull() {
        assertThrows(NullPointerException.class, () -> {
            PasswordUtils.hasNumber(null);
        });
    }
}