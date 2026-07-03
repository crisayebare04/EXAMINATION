/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DELL
 */
public class Rectangle extends Shape {

    private double width;
    private double height;

    public Rectangle(double width,
                     double height)
            throws InvalidShapeException {

        if (width <= 0 || height <= 0) {

            throw new InvalidShapeException(
                    "Invalid rectangle dimensions");
        }

        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void resize(double factor) {

        if (factor <= 0) {
            throw new IllegalArgumentException(
                    "Factor must be positive");
        }

        width *= factor;
        height *= factor;
    }

    @Override
    public String toString() {
        return "Rectangle " +
                width + " x " + height;
    }
}
    