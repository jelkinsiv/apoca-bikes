package apocabikes.states;

import apocabikes.GameEngine;

public class WorldGenerationState extends BaseState {

    @Override
    public void execute(GameEngine engine) {
        showLine("Generating the apocalypse...");
        Level startLevel = WorldBuild.buildWorld();
        engine.setCurrentLevel(startLevel);




        engine.setGameState(new PlayingState());
    }
    
}
