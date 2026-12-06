package org.project.reflect.objects.obstacles;


import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import org.project.reflect.MainApplication;

public class Window extends Obstacle{
    public Window(double x, double y, double tx, double ty) {
        this(new Rectangle(x, y));// встановлює розміри прямокутника
        this.shape().fillProperty().set(new Color(0f,1f,1f,0.5f)); // міняє колір на півпрозорий голубий
        shape().setTranslateX(tx);// х координата
        shape().setTranslateY(ty);// у координата
    }
    public Window(Shape n) {
        super(n);
    }

    //повертає координати центра вікна
    public Point2D center(){
        return new Point2D(((Rectangle)this.shape()).getWidth()/2 + this.shape().getTranslateX(), ((Rectangle)this.shape()).getHeight()/2 + this.shape().getTranslateY());
    }
}
