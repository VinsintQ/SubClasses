package com.generalassembly.oop;

public class Rectangel extends Shape{

    private double height ;
    private double width ;

    public Rectangel(double width, double height) {
        this.width = width;
        this.height = height;
    }
     public double getCircumference(){

        return ((width*2 )+ (height*2));
    }
    public double getArea(){
        return width*height ;
    }
}
