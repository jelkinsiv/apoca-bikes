package apocabikes;

import java.util.Scanner;

import apocabikes.models.Player;
import apocabikes.models.Level;
import apocabikes.states.GameState;
import apocabikes.states.MainMenuState;

public class GameEngine {
    private final Scanner scanner;
    private Player player;
    private GameState currentState;
    private Level currentWorld;

    public GameEngine(Scanner scanner) {
        this.scanner = scanner;
        this.currentState = new MainMenuState();
    }

    public void start() {
        while(currentState != null){
            currentState.execute(this);
        }
    }

    public Scanner getScanner() {
        return scanner;
    }

    public void setGameState(GameState gameState) {
        this.currentState = gameState;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }

    public void setCurrentLevel(Level currentWorld) {
        this.currentWorld = currentWorld;
    }

    public Level getCurrentWorld() {
        return currentWorld;
    }
}
