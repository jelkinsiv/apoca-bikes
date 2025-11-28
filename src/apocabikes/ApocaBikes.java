package apocabikes;
import java.util.Scanner;

public class ApocaBikes {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        var gameEngine = new GameEngine(scanner);
        gameEngine.start();

        scanner.close();
    }
}