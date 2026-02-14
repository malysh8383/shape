package org.example;
public class Main {
    public static void main(String[] args) {
        Shape  shapes [] = new Shape[2];
        shapes[0] = new Circle(4.1);
        shapes[1] = new Rectangle(7.1, 4.2);

        for (Shape s : shapes) {
            System.out.println(s.getArea());
        }

    }
}