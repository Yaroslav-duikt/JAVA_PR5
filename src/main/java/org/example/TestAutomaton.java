package org.example;

public class TestAutomaton {

    public State process(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Вхідний рядок не може бути null");
        }

        State state = State.S;
        for (char symbol : input.toCharArray()) {
            state = nextState(state, symbol);
        }
        return state;
    }

    protected State nextState(State state, char symbol) {
        return switch (state) {
            case S -> symbol == 'T' ? State.ONE : State.S;
            case ONE -> symbol == 'E' ? State.TWO : State.S;
            case TWO -> symbol == 'S' ? State.THREE : State.S;
            case THREE -> symbol == 'T' ? State.F : State.S;
            case F -> State.F;
        };
    }
}
