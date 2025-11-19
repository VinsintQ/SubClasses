package com.generalassembly.oop;

public class Shape {
    public double getCircumference() {
        return 0;
    }

    public double getArea() {
        return 0;
    }
    private static String getCircumferenceAndArea(Shape shape){
            return "Shape Type : "+shape.getClass().getSimpleName()+"   circumference,area = "+
                    shape.getCircumference()+","+shape.getArea();
    }
    public static void main(String[] args) {

        Triangle a = new Triangle(3,4,5);
        Square b = new Square(4);
        Rectangel c = new Rectangel(4,5);
        Circle d = new Circle(4);
        System.out.println(getCircumferenceAndArea(a));
        System.out.println(getCircumferenceAndArea(b));
        System.out.println(getCircumferenceAndArea(c));
        System.out.println(getCircumferenceAndArea(d));
    }
}