package apocabikes.world;

public class WorldBuilder {
    public static Level buildWorld(){

        var level1 = buildLevel1();
        var level2 = buildLevel2();

        level1.setNextLevel(level2);
        level2.setNextLevel(null);

    }
}
