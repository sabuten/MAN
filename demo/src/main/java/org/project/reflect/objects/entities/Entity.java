package org.project.reflect.objects.entities;

import javafx.geometry.Point2D;
import javafx.scene.shape.Shape;
import org.project.reflect.objects.GameObject;


public abstract class Entity extends GameObject {
    private Point2D velocity; //швидкість об'єкта у вигляді вектора

    public Entity(Shape shape, Point2D velocity){
        super(shape);
        this.velocity = velocity;
    }
    //рухає об'єкт вперед
    public void move(){
            shape().setTranslateX(
                    shape().getTranslateX() + velocity.getX()
            );

            shape().setTranslateY(
                    shape().getTranslateY() + velocity.getY()
            );

            if (velocity.magnitude() > 0) {
                double angle = Math.toDegrees(
                        Math.atan2(velocity.getY(), velocity.getX())
                );
                shape().setRotate(angle);
            }
    }
    //отримує вектор швидкості
    public Point2D getVelocity() {
        return velocity;
    }
    //заміняє вектор швидкості
    public void setVelocity(Point2D v){
        this.velocity = v;
    }
}
