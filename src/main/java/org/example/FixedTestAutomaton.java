package org.example;

public class FixedTestAutomaton extends TestAutomaton {

    @Override
    protected State nextState(State state, char symbol) {
        if (symbol == 'T' && (state == State.ONE || state == State.TWO)) {
            return State.ONE;
        }
        return super.nextState(state, symbol);
    }
}
