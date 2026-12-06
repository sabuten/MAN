package org.project.reflect.objects.obstacles;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Wall extends Obstacle{

    public Wall(double x, double y, double tx, double ty) {
        super(new Rectangle(x,y));
        shape().setFill(Color.WHITE);
        shape().setTranslateX(tx);
        shape().setTranslateY(ty);
    }
}
