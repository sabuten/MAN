package org.project.reflect.objects;

import javafx.scene.shape.Shape;

public abstract class GameObject {
    private final Shape shape; //вигляд об'єкту, описаний геометричною формою

    public GameObject(Shape shape){
        this.shape = shape;
    }

    //повертає зовнішній вигляд об'єкту
    public Shape shape(){
        return shape;
    }
}
