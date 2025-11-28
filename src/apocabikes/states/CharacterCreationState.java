package apocabikes.states;

import apocabikes.GameEngine;
import apocabikes.models.Player;

public class CharacterCreationState extends BaseState {

    @Override
    public void execute(GameEngine engine) {

        System.out.println("--- APOCA-BIKES ---");
        System.out.print("Enter your name: ");

        var scanner = engine.getScanner();
        var name = scanner.nextLine();
        var player = new Player(name);

        engine.setPlayer(player);

        System.out.println("Welcome, " + player.getName());

        engine.setGameState(new PlayingState());
    }
    
}
