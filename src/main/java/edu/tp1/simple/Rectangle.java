package edu.tp1.simple;

public class Rectangle {
    private final double height;
    private final double width;

    public Rectangle(double width, double height) {
        if (height < 0 || width < 0) {
            throw new IllegalArgumentException("Length and width must be non-negative.");
        }
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public double area(){
        return width * height;
    }

    public double perimeter(){
        return 2 * (width + height);
    }

    public Rectangle scale(double factor) {
        if (factor < 0) {
            throw new IllegalArgumentException("Factor must be non-negative.");
        }
        
        return new Rectangle(width * factor, height * factor);
    }
}
