package apocabikes.states;

public abstract class BaseState implements GameState {
    protected void showLine(String text) {
        System.out.println(text);
    }

    protected void show(String text) {
        System.out.print(text);
    }

    protected void showSeparator(){
        System.out.println("----------------------------------------");
    }
}
