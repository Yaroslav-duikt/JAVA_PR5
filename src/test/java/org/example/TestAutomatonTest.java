package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class TestAutomatonTest {

    private final TestAutomaton automaton = new TestAutomaton();

    @ParameterizedTest(name = "стан {0}, символ {1} -> {2}")
    @CsvSource({
            "S, T, ONE",
            "S, E, S",
            "S, S, S",
            "S, a, S",
            "ONE, E, TWO",
            "ONE, T, S",
            "ONE, S, S",
            "ONE, a, S",
            "TWO, S, THREE",
            "TWO, T, S",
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
        assertEquals(expected, automaton.nextState(current, symbol));
    }

    @ParameterizedTest(name = "\"{0}\" -> S")
    @ValueSource(strings = {
            "",
            " ",
            "a",
            "abc",
            "12345",
            "ES",
            "test",
            "Test",
            "TESabc",
            "привіт"
    })
    void testFinalStateS(String input) {
        assertEquals(State.S, automaton.process(input));
    }

    @ParameterizedTest(name = "\"{0}\" -> 1")
    @ValueSource(strings = {
            "T",
            "abcT",
            "EST",
            "TSET",
            "T EST",
            "TEsT"
    })
    void testFinalStateOne(String input) {
        assertEquals(State.ONE, automaton.process(input));
    }

    @ParameterizedTest(name = "\"{0}\" -> 2")
    @ValueSource(strings = {"TE", "abcTE", "TESaTE"})
    void testFinalStateTwo(String input) {
        assertEquals(State.TWO, automaton.process(input));
    }

    @ParameterizedTest(name = "\"{0}\" -> 3")
    @ValueSource(strings = {"TES", "abcTES", "TEaTES"})
    void testFinalStateThree(String input) {
        assertEquals(State.THREE, automaton.process(input));
    }

    @ParameterizedTest(name = "\"{0}\" -> F")
    @ValueSource(strings = {
            "TEST",
            "TESTabc",
            "abcTEST",
            "abcTESTabc",
            "TESTTEST",
            "TESTTES",
            "TESaTEST",
            "TEaTEST",
            "123 TEST !"
    })
    void testFinalStateF(String input) {
        assertEquals(State.F, automaton.process(input));
    }

    @Test
    void testNullInput() {
        assertThrows(IllegalArgumentException.class, () -> automaton.process(null));
    }

    @ParameterizedTest(name = "{0} -> \"{1}\"")
    @CsvSource({"S, S", "ONE, 1", "TWO, 2", "THREE, 3", "F, F"})
    void testStateName(State state, String expected) {
        assertEquals(expected, state.toString());
    }
}
