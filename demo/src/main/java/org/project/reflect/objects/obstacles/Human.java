package org.project.reflect.objects.obstacles;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;


public class Human extends Obstacle{
    public Human(double r, double tx, double ty) {
        super(new Circle(r));
        shape().setFill(Color.WHITE);
        shape().setTranslateX(tx);
        shape().setTranslateY(ty);
    }
}
