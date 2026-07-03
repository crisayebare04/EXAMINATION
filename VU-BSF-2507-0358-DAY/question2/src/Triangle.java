/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DELL
 */
public class Triangle extends Shape {

    private double a;
    private double b;
    private double c;

    public Triangle(double a,
                    double b,
                    double c)
            throws InvalidShapeException {

        if (a <= 0 || b <= 0 || c <= 0 ||
                a + b <= c ||
                a + c <= b ||
                b + c <= a) {

            throw new InvalidShapeException(
                    "Invalid Triangle");
        }

        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double getPerimeter() {
        return a + b + c;
    }

    @Override
    public double getArea() {

        double s = getPerimeter() / 2;

        return Math.sqrt(
                s * (s - a)
                  * (s - b)
                  * (s - c)
        );
    }

    @Override
    public void resize(double factor) {

        if (factor <= 0) {
            throw new IllegalArgumentException(
                    "Factor must be positive");
        }

        a *= factor;
        b *= factor;
        c *= factor;
    }

    @Override
    public String toString() {
        return "Triangle (" +
                a + "," +
                b + "," +
                c + ")";
    }
}
    
