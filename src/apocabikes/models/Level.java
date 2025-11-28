package apocabikes.models;

import java.util.List;

public class Level {
    private String name;
    private Location startLocation;
    private Location endLocation;
    private List<Location> locations;
    private Level nextLevel;

    public Level(String name, Location startLocation, Location endLocation, List<Location> locations) {
        this.name = name;
        this.startLocation = startLocation;
        this.endLocation = endLocation;
        this.locations = locations;
    }

    public void setNextLevel(Level nextWorld) {
        this.nextLevel = nextWorld;
    }

    public Level getNextLevel() {
        return nextLevel;
    }

    public String getName() {
        return name;
    }

    public Location getEndLocation() {
        return endLocation;
    }

    public Location getStartLocation() {
        return startLocation;
    }

    public List<Location> getLocations() {
        return locations;
    }
}
