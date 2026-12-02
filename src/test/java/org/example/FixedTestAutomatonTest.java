package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class FixedTestAutomatonTest {

    private final TestAutomaton original = new TestAutomaton();
    private final FixedTestAutomaton fixed = new FixedTestAutomaton();

    @ParameterizedTest(name = "\"{0}\" -> F")
    @ValueSource(strings = {
            "TTEST",
            "TTTTEST",
            "TETEST",
            "TETETETEST",
            "TTTETEST",
            "TETTTEST",
            "abcTTESTabc",
            "abcTETESTabc"
    })
    void testFixedCases(String input) {
        assertNotEquals(State.F, original.process(input), "Автомат за схемою не мав знайти слово");
        assertEquals(State.F, fixed.process(input), "Виправлений автомат мав знайти слово");
    }

    @ParameterizedTest(name = "\"{0}\" -> F")
    @ValueSource(strings = {"TTTEST", "TETETEST", "TTETEST", "TETTEST"})
    void testCasesFoundByBoth(String input) {
        assertEquals(State.F, original.process(input));
        assertEquals(State.F, fixed.process(input));
    }

    @ParameterizedTest(name = "стан {0}, символ {1} -> {2}")
    @CsvSource({
            "S, T, ONE",
            "S, E, S",
            "S, S, S",
            "S, a, S",
            "ONE, E, TWO",
            "ONE, T, ONE",
            "ONE, S, S",
            "ONE, a, S",
            "TWO, S, THREE",
            "TWO, T, ONE",
            "TWO, E, S",
            "TWO, a, S",
            "THREE, T, F",
            "THREE, E, S",
            "THREE, S, S",
            "THREE, a, S",
            "F, T, F",
            "F, E, F",
            "F, S, F",
            "F, a, F"
    })
    void testNextState(State current, char symbol, State expected) {
        assertEquals(expected, fixed.nextState(current, symbol));
    }

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "'', S",
            "abc, S",
            "test, S",
            "TESabc, S",
            "TTESabc, S",
            "T, ONE",
            "TT, ONE",
            "TET, ONE",
            "TSET, ONE",
            "TE, TWO",
            "TTE, TWO",
            "abcTES, THREE",
            "TETES, THREE",
            "TEST, F",
            "abcTESTabc, F",
            "TESTTES, F"
    })
    void testProcess(String input, State expected) {
        assertEquals(expected, fixed.process(input));
    }

    @Test
    void testNullInput() {
        assertThrows(IllegalArgumentException.class, () -> fixed.process(null));
    }
}
