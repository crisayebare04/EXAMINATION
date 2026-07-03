/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DELL
 */
public class ShapeDemo {

    public static void printAreas(
            Shape[] shapes) {

        for (Shape s : shapes) {

            System.out.println(
                    s +
                    " Area = " +
                    s.getArea()
            );
        }
    }

    public static Shape largest(
            Shape[] shapes) {

        Shape largest = shapes[0];

        for (Shape s : shapes) {

            if (s.getArea() >
                    largest.getArea()) {

                largest = s;
            }
        }

        return largest;
    }

    public static void main(
            String[] args) {

        try {

            Shape[] shapes = {

                new Circle(5),

                new Rectangle(
                        4,
                        6),

                new Triangle(
                        3,
                        4,
                        5)
            };

            printAreas(shapes);

            System.out.println(
                    "\nLargest Shape:"
            );

            System.out.println(
                    largest(shapes)
            );

            Triangle badTriangle =
                    new Triangle(
                            1,
                            2,
                            10);

        }
        catch (
                InvalidShapeException e) {

            System.out.println(
                    "Exception Caught: "
                    + e.getMessage()
            );
        }
    }
}
