package org.project.reflect.views;

import javafx.geometry.Point2D;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import org.project.reflect.objects.entities.Entity;
import org.project.reflect.objects.entities.Shard;
import org.project.reflect.objects.obstacles.*;
import javafx.scene.control.Button;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MainView {

    private int b = 0;
    private final BorderPane view; // зберігає інші Parent
    private final Pane gameObjects; //зберігає об'єкти класу GameObject
    private final List<Shard> t;
    private final List<Building> buildings;

    public MainView(){
        view = new BorderPane();
        gameObjects = new Pane();
        buildings = new ArrayList<>();
        view.setCenter(gameObjects);
        view.setBackground(Background.EMPTY);
        t = new ArrayList<>();

        VBox vBox = new VBox();

        construct();

        for (Obstacle o : buildings.get(b).getObstacles()){
            gameObjects.getChildren().add(o.shape());
        }

        for (int i=0;i<2;i++){
            HBox hBox = new HBox();
            for (int j=0;j<3;j++){
                int num = (j+1) + i*3;
                Button button = new Button(String.valueOf((j+1) + i*3));
                button.setPrefSize(50, 50);
                button.setOnAction(event -> {
                    b=num-1;
                    gameObjects.getChildren().clear();
                    t.clear();
                    for (Obstacle o : buildings.get(b).getObstacles()){
                        gameObjects.getChildren().add(o.shape());
                    }
                });
                hBox.getChildren().add(button);
            }
            vBox.getChildren().add(hBox);
        }

        view.setTop(vBox);
    }
    //повертає Parent об'єкт
    public BorderPane getView(){
        for (Entity test : t){
            gameObjects.getChildren().add(test.shape());
        }
        return view;
    }

    public List<Shard> getT(){
        return t;
    }

    public void spawn(MouseEvent e){
        Point2D p = gameObjects.sceneToLocal(e.getSceneX(),e.getSceneY());
        Window w = buildings.get(b).getWindows().stream().sorted(Comparator.comparing(w1 -> w1.center().subtract(p).magnitude())).collect(Collectors.toCollection(ArrayList::new)).getFirst();

        Shard s = new Shard(p.getX(), p.getY(), w);
        gameObjects.getChildren().add(s.shape());
        gameObjects.getChildren().add(s.getCurrentTrail());
        t.add(s);
    }

    private void construct(){
        List<Obstacle> fir = List.of(new Wall(400, 10, 400, 600),
                new Wall(10,210, 800, 400),
                new Wall(133, 10, 400, 400),
                new Window(133,10, 533, 400),
                new Wall(134,10, 666, 400),
                new Wall(10,210, 400, 400),
                new Human(30,  600, 500));

        buildings.add(new Building(fir));

        List<Obstacle> sec = List.of(new Wall(600, 10, 200, 600),
                new Wall(10,210, 800, 400),
                new Wall(10,210, 200, 400),
                new Wall(150, 10, 200, 400),
                new Window(100, 10, 350, 400),
                new Wall(100, 10, 450, 400),
                new Window(100, 10, 550, 400),
                new Wall(150, 10, 650, 400),
                new Human(30, 245, 500),
                new Human(30, 505, 500),
                new Human(30, 755, 500));


        buildings.add(new Building(sec));

        List<Obstacle> thi = List.of(new Wall(210, 10, 500, 600),
                new Wall(10,310, 700, 290),
                new Wall(10,310, 500, 290),
                new Wall(55, 10, 500, 290),
                new Window(100, 10, 555, 290),
                new Wall(50, 10, 650, 290),
                new Human(30, 605, 500),
                new Human(15, 527, 320),
                new Human(15, 683, 580)
              );


        buildings.add(new Building(thi));

        List<Obstacle> four = List.of(new Wall(410, 10, 400, 580),
                new Wall(10, 300, 390, 290),
                new Wall(260, 10, 400, 290),
                new Wall(10, 450, 800, 140),
                new Wall(10, 150, 650, 140),
                new Wall(25, 10, 660, 140),
                new Window(90, 10, 685, 140),
                new Wall(25, 10, 775, 140),
                new Human(25, 425, 325),
                new Human(25, 425, 555)
        );


        buildings.add(new Building(four));

        List<Obstacle> fif = List.of(new Wall(240, 10, 200, 380),
                new Wall(10, 110, 190, 280),
                new Wall(240, 10, 200, 280),
                new Wall(10, 50, 440, 240),
                new Wall(60, 10, 440, 240),
                new Window(60, 10, 500, 240),
                new Wall(130, 10, 560, 240),
                new Wall(10, 70, 440, 380),
                new Wall(180, 10, 440, 440),
                new Wall(10, 50, 610, 240),
                new Wall(10, 70, 610, 380),
                new Window(110, 10, 690, 240),
                new Wall(70, 10, 800, 240),
                new Wall(10, 280, 870, 240),
                new Wall(270, 10, 610, 510),
                new Wall(10, 60, 610, 450),
                new Human(15, 215, 365),
                new Human(15, 500, 425),
                new Human(15, 835, 265)
        );


        buildings.add(new Building(fif));

        List<Obstacle> six = List.of(new Wall(50, 10, 200, 230),
                new Window(70, 10, 250, 230),
                new Wall(50, 10, 320, 230),
                new Wall(10, 240, 200, 230),
                new Wall(10, 150, 360, 230),
                new Wall(720, 10, 200, 470),
                new Wall(60, 10, 370, 370),
                new Wall(110, 10, 510, 370),
                new Wall(10, 140, 420, 230),
                new Wall(70, 10, 430, 230),
                new Window(90, 10, 500, 230),
                new Wall(70, 10, 590, 230),
                new Wall(10, 140, 610, 230),
                new Window(200, 10, 660, 230),
                new Wall(50, 10, 860, 230),
                new Wall(10, 240, 910, 230),
                new Human(20, 230, 260),
                new Human(20, 550, 445),
                new Human(20, 750, 445),
                new Human(20, 590, 350)
        );


        buildings.add(new Building(six));


    }

    public Building getBuilding() {
        return buildings.get(b);
    }
}
