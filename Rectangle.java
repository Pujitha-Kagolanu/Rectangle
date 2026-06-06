package com;

public class Rectangle {
    double length;
    double width;

    Rectangle(double l, double w) {
        length = l;
        width = w;
    }

    double area() {
        return length * width;
    }

    double perimeter() {
        return 2 * (length + width);
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(10, 5);
        Rectangle r2 = new Rectangle(8, 4);

        System.out.println("Rectangle 1");
        System.out.println("Area = " + r1.area());
        System.out.println("Perimeter = " + r1.perimeter());

        System.out.println();

        System.out.println("Rectangle 2");
        System.out.println("Area = " + r2.area());
        System.out.println("Perimeter = " + r2.perimeter());
    }
}