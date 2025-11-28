package apocabikes.states;

import apocabikes.GameEngine;

public interface GameState {
    void execute(GameEngine engine);
}
