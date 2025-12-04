package se.yrgo.libraryapp.validators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

public class UsernameTest {

    @ParameterizedTest
    @ValueSource(strings = { "Forb", "YabbaDabbaDoo", "Glorb900" })
    void checkCorrectUsername(String string) {
        assertThat(Username.validate(string)).isTrue();
    }

    @ParameterizedTest
    @ValueSource(strings = { "user name", "RX78-2 g", " us  -er990 ", "L" })
    void checkIncorrectUsername(String string) {
        assertThat(Username.validate(string)).isFalse();
    }

    @ParameterizedTest
    @EmptySource
    void checkEmpty(String string) {
        assertThat(Username.validate(string)).isFalse();
    }

    @Test
    void correctUsername() {
        assertTrue(Username.validate("bosse"));
    }

    @Test
    void incorrectUsername() {
        assertFalse(Username.validate("name with space"));
    }
}
