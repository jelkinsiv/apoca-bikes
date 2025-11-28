package apocabikes.states;

import apocabikes.GameEngine;

public class PlayingState extends BaseState {

    @Override
    public void execute(GameEngine engine) {
        var player = engine.getPlayer();
        //Get location once I add locations

        render();
        playerInput(engine);
        
    }

    private void playerInput(GameEngine engine) {
        var scanner = engine.getScanner();

        if (scanner.hasNextLine()) {
            var input = scanner.nextLine().trim().toUpperCase();
            processCommand(input, engine);
        }
    }

    private void processCommand(String input, GameEngine engine) {
        if (isNumber(input)){
            // TODO: Actually do this when we get locations
            showLine("Heading North");
        }else{
            switch (input.toUpperCase()) {
                case "Q" -> engine.setGameState(new EndGameState());
                default -> showLine("Invalid Option. Try Again");
            }
        }
    }

    private void render() {
        showSeparator();
        showLine("This is our current location");
        show("(1)Head North");
        show("(Q)uit");
        showLine("");
        show("> ");
    }

    private boolean isNumber(String string) {
        return string.matches("\\d+");
    }
}
