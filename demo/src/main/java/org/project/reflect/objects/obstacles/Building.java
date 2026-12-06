package org.project.reflect.objects.obstacles;

import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Building {
    private final List<Obstacle> obstacles;

    public Building(List<Obstacle> obstacles){
        this.obstacles = obstacles;
    }

    public List<Obstacle> getObstacles() {
        return obstacles;
    }

    public List<Window> getWindows(){
        return this.obstacles.stream().filter(obs -> obs instanceof Window).map(Window.class::cast).collect(Collectors.toCollection(ArrayList::new));
    }
}
