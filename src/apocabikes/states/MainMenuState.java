package apocabikes.states;

import apocabikes.GameEngine;

public class MainMenuState extends BaseState {

    @Override
    public void execute(GameEngine engine) {
        showLine("*--- APOCA BIKES ---*");
        showLine("1. New  Game");
        showLine("2. Quit");
        show("> ");

        var scanner = engine.getScanner();
        if (scanner.hasNextLine()) {
            var input = scanner.nextLine().trim();

            switch (input) {
                case "1" -> engine.setGameState(new CharacterCreationState());
                case "2" -> {
                    showLine("Goodbye.");
                    engine.setGameState(null);
                }
                default -> showLine("Invalid Command.");
            }

        }
    }
}
