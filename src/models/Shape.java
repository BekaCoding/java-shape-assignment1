package models;

import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point point) {
        points.add(point);
    }

    public double calculatePerimeter() {
        int size = points.size();
        if (size < 2) {
            return 0;
        }

        double perimeter = 0;
        for (int i = 0; i < size; i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % size);
            perimeter += current.distance(next);
        }
        return perimeter;
    }

    public double getAverageSide() {
        if (points.size() < 2) {
            return 0;
        }
        return calculatePerimeter() / points.size();
    }

    public double getLongestSide() {
        int size = points.size();
        if (size < 2) {
            return 0;
        }

        double maxSide = 0;
        for (int i = 0; i < size; i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % size);
            double side = current.distance(next);
            if (side > maxSide) {
                maxSide = side;
            }
        }
        return maxSide;
    }
}