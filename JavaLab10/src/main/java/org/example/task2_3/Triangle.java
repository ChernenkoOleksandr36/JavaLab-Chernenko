package org.example.task2_3;

public class Triangle extends Shape {
    private double base;
    private double height;

    public Triangle(String shapeColor, double base, double height) {
        super(shapeColor);
        this.base = base;
        this.height = height;
    }

    @Override
    public double calcArea() {
        return 0.5 * base * height;
    }

    @Override
    public void draw() {
        System.out.println("Малюємо трикутник колір: " + getShapeColor());
    }

    @Override
    public String toString() {
        return "Трикутник [" + super.toString() + ", основа=" + base + ", висота=" + height + ", площа=" + String.format("%.2f", calcArea()) + "]";
    }
}
