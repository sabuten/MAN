package org.project.reflect;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Point2D;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.project.reflect.objects.entities.CollisionUtil;
import org.project.reflect.objects.entities.Shard;
import org.project.reflect.objects.obstacles.Human;
import org.project.reflect.objects.obstacles.Obstacle;
import org.project.reflect.objects.obstacles.Window;
import org.project.reflect.views.MainView;
import java.util.Iterator;
import java.util.List;

public class MainApplication extends Application {
    public static final int HEIGHT = 900;
    public static final int WIDTH = 1200;
    @Override
    public void start(Stage stage){
        MainView view = new MainView();
        List<Shard> t = view.getT();

        BorderPane v = view.getView();
        Scene scene = new Scene(v, WIDTH, HEIGHT,Color.BLACK);

        new AnimationTimer(){
            @Override
            public void handle(long l) {
                Iterator<Shard> iterator = t.iterator();

                while (iterator.hasNext()) {
                    Shard shard = iterator.next();

                    if (!updateShard(shard, view)) {
                        iterator.remove();
                        ((Pane)v.getCenter()).getChildren().removeAll(shard.shape());
                    }
                }

            }
        }.start();

        scene.setOnMousePressed(view::spawn);

        stage.setScene(scene);
        stage.show();
    }

    private boolean updateShard(Shard shard, MainView view) {
        final int STEPS = 8;
        final double EPSILON = 0.01;

        for (int i = 0; i < STEPS; i++) {

            shard.moveStep(1.0 / STEPS);

            for (Obstacle obstacle : view.getBuilding().getObstacles()) {

                if (obstacle instanceof Window) continue;

                CollisionUtil.Collision collision =
                        CollisionUtil.getCollision(
                                CollisionUtil.getVertices(shard.shape()),
                                CollisionUtil.getVertices(obstacle.shape())
                        );

                if (collision == null) continue;

                if (obstacle instanceof Human) {
                    shard.getCurrentTrail().setStroke(shard.isCanBounce() ? Color.RED : Color.ORANGE);
                    return false;
                }

                Point2D normal = collision.normal();

                double dot = shard.getVelocity().dotProduct(normal);

                Point2D correction = normal.multiply(
                        collision.depth() + EPSILON
                );

                shard.shape().setTranslateX(
                        shard.shape().getTranslateX() + correction.getX()
                );

                shard.shape().setTranslateY(
                        shard.shape().getTranslateY() + correction.getY()
                );

                if (dot < 0 && !shard.bounce(normal)) {
                    return false;
                }

                break;
            }

            shard.updateTrail();

            if (shard.shouldRemove()) {
                return false;
            }
        }

        return true;
    }

}
