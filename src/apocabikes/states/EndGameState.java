package apocabikes.states;

import apocabikes.GameEngine;

public class EndGameState extends BaseState {

    @Override
    public void execute(GameEngine engine) {
        showLine("You take a rest...");
        engine.setGameState(null);
    }
}