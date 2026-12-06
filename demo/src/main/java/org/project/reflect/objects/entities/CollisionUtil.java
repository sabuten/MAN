package org.project.reflect.objects.entities;

import javafx.geometry.Point2D;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;

import java.util.ArrayList;
import java.util.List;

public class CollisionUtil {
    public static List<Point2D> getVertices(Shape shape) {
        List<Point2D> vertices = new ArrayList<>();

        if (shape instanceof Polygon polygon) {
            List<Double> points = polygon.getPoints();

            for (int i = 0; i < points.size(); i += 2) {
                vertices.add(shape.localToParent(
                        points.get(i),
                        points.get(i + 1)
                ));
            }

        } else if (shape instanceof Rectangle rectangle) {
            double x = rectangle.getX();
            double y = rectangle.getY();
            double w = rectangle.getWidth();
            double h = rectangle.getHeight();

            vertices.add(shape.localToParent(x, y));
            vertices.add(shape.localToParent(x + w, y));
            vertices.add(shape.localToParent(x + w, y + h));
            vertices.add(shape.localToParent(x, y + h));

        } else if (shape instanceof Circle circle) {
            int segments = 32;
            double radius = circle.getRadius();

            for (int i = 0; i < segments; i++) {
                double angle = 2 * Math.PI * i / segments;

                double x = circle.getCenterX() + radius * Math.cos(angle);
                double y = circle.getCenterY() + radius * Math.sin(angle);

                vertices.add(shape.localToParent(x, y));
            }
        }

        return vertices;
    }

    public static double[] project(List<Point2D> vertices, Point2D axis) {
        double min = Double.POSITIVE_INFINITY;
        double max = Double.NEGATIVE_INFINITY;

        for (Point2D vertex : vertices) {
            double projection = vertex.dotProduct(axis);

            min = Math.min(min, projection);
            max = Math.max(max, projection);
        }

        return new double[]{min, max};
    }

    public static boolean overlaps(
            List<Point2D> a,
            List<Point2D> b
    ) {
        List<List<Point2D>> polygons = List.of(a, b);

        for (List<Point2D> polygon : polygons) {
            for (int i = 0; i < polygon.size(); i++) {

                Point2D p1 = polygon.get(i);
                Point2D p2 = polygon.get((i + 1) % polygon.size());

                Point2D edge = p2.subtract(p1);
                Point2D axis = new Point2D(-edge.getY(), edge.getX())
                        .normalize();

                double[] pa = project(a, axis);
                double[] pb = project(b, axis);

                if (pa[1] < pb[0] || pb[1] < pa[0]) {
                    return false;
                }
            }
        }

        return true;
    }

    public record Collision(Point2D normal, double depth) {}

    public static Collision getCollision(
            List<Point2D> a,
            List<Point2D> b
    ) {
        List<List<Point2D>> polygons = List.of(a, b);

        double minOverlap = Double.POSITIVE_INFINITY;
        Point2D bestAxis = null;

        Point2D centerA = getCenter(a);
        Point2D centerB = getCenter(b);

        for (List<Point2D> polygon : polygons) {
            for (int i = 0; i < polygon.size(); i++) {

                Point2D p1 = polygon.get(i);
                Point2D p2 = polygon.get((i + 1) % polygon.size());

                Point2D edge = p2.subtract(p1);
                Point2D axis = new Point2D(-edge.getY(), edge.getX())
                        .normalize();

                double[] pa = project(a, axis);
                double[] pb = project(b, axis);

                double overlap = Math.min(
                        pa[1] - pb[0],
                        pb[1] - pa[0]
                );

                if (overlap <= 0) {
                    return null;
                }

                if (overlap < minOverlap) {
                    minOverlap = overlap;

                    if (centerA.subtract(centerB).dotProduct(axis) < 0) {
                        axis = axis.multiply(-1);
                    }

                    bestAxis = axis;
                }
            }
        }

        return new Collision(bestAxis, minOverlap);
    }

    private static Point2D getCenter(List<Point2D> vertices) {
        Point2D sum = Point2D.ZERO;

        for (Point2D p : vertices) {
            sum = sum.add(p);
        }

        return sum.multiply(1.0 / vertices.size());
    }

}
