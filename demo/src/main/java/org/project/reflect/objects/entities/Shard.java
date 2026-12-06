package org.project.reflect.objects.entities;

import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Polyline;
import org.project.reflect.MainApplication;
import org.project.reflect.objects.obstacles.Window;

public class Shard extends Entity{
    private boolean canBounce; //чи відбувався до цього відскок
    private final Polyline trail;//траєкторія

    public Shard(double x, double y, Window w) {
        super(new Polygon(-10,-5 ,-10,5 ,10,0), Point2D.ZERO);
        this.shape().fillProperty().set(Color.WHITE);
        this.shape().setTranslateX(x);
        this.shape().setTranslateY(y);

        canBounce = true;

        double angle = Math.atan2(
                w.center().getY() - y,
                w.center().getX() - x
        );

        this.shape().setRotate(Math.toDegrees(angle));

        setVelocity(new Point2D(
                Math.cos(angle) * 4,
                Math.sin(angle) * 4
        ));

        trail = new Polyline();
        trail.setStroke(Color.WHITE);
        trail.setStrokeWidth(2);

        trail.getPoints().addAll(x, y);
        this.shape().setRotate(Math.toDegrees(Math.atan2(w.center().getY() - y,
                w.center().getX()- x)));
    }

    //визначає чи варто видаляти уламок зі сцени
    public boolean shouldRemove(){
        return shape().getTranslateX()<-1000 || shape().getTranslateX()>MainApplication.WIDTH+1000 ||
                shape().getTranslateY()<-1000 || shape().getTranslateY()>MainApplication.HEIGHT+1000;
    }

    //рухає вперед та продовжує траєкторію
    @Override
    public void move() {
        super.move();
        updateTrail();
    }

    //повертає траєкторію
    public Polyline getCurrentTrail() {
        return trail;
    }


    public boolean bounce(Point2D normal) {
        if (canBounce) {
            Point2D velocity = getVelocity();
            double dot = velocity.dotProduct(normal);
            if (dot < 0) {
                Point2D newVelocity = velocity.subtract(normal.multiply(2 * dot));
                setVelocity(newVelocity);

                double angle = Math.atan2(newVelocity.getY(), newVelocity.getX());
                shape().setRotate(Math.toDegrees(angle));
            }
            canBounce = false;
            return true;
        }
        return false;
    }

    public void moveStep(double fraction) {
        Point2D displacement = getVelocity().multiply(fraction);

        shape().setTranslateX(
                shape().getTranslateX() + displacement.getX()
        );

        shape().setTranslateY(
                shape().getTranslateY() + displacement.getY()
        );
    }

    public void updateTrail() {
        trail.getPoints().addAll(
                shape().getTranslateX(),
                shape().getTranslateY()
        );
    }

    public boolean isCanBounce() {
        return canBounce;
    }
}
